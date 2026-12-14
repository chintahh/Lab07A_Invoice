import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Swing GUI for creating an invoice: enter the billing address, add line items, and watch the
 * formatted invoice in a text area.
 */
public class InvoiceFrame extends JFrame
{
    private final Invoice invoice = new Invoice(new Address("", "", "", "", ""));

    private final JTextField nameField = new JTextField(18);
    private final JTextField streetField = new JTextField(18);
    private final JTextField cityField = new JTextField(10);
    private final JTextField stateField = new JTextField(3);
    private final JTextField zipField = new JTextField(6);

    private final JTextField descriptionField = new JTextField(18);
    private final JTextField priceField = new JTextField(8);
    private final JTextField quantityField = new JTextField(5);
    private final JButton addButton = new JButton("Add Line Item");

    private final JButton displayButton = new JButton("Display Invoice");
    private final JTextArea invoiceArea = new JTextArea(18, 62);

    public InvoiceFrame()
    {
        super("Invoice");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                confirmQuit();
            }
        });

        setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel left = new JPanel(new BorderLayout(0, 10));
        left.add(createAddressPanel(), BorderLayout.NORTH);
        left.add(createItemPanel(), BorderLayout.CENTER);
        add(left, BorderLayout.WEST);

        invoiceArea.setEditable(false);
        invoiceArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel right = new JPanel(new BorderLayout());
        right.setBorder(BorderFactory.createTitledBorder("Invoice"));
        right.add(new JScrollPane(invoiceArea), BorderLayout.CENTER);
        add(right, BorderLayout.CENTER);

        JButton clearButton = new JButton("New Invoice");
        JButton quitButton = new JButton("Quit");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttons.add(displayButton);
        buttons.add(clearButton);
        buttons.add(quitButton);
        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addLineItem());
        displayButton.addActionListener(e -> displayInvoice());
        clearButton.addActionListener(e -> newInvoice());
        quitButton.addActionListener(e -> confirmQuit());

        refresh();
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createAddressPanel()
    {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Bill To"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 5, 3, 5);
        c.anchor = GridBagConstraints.WEST;

        row(panel, c, 0, "Name:", nameField);
        row(panel, c, 1, "Street:", streetField);
        row(panel, c, 2, "City:", cityField);
        row(panel, c, 3, "State:", stateField);
        row(panel, c, 4, "Zip:", zipField);
        return panel;
    }

    private JPanel createItemPanel()
    {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Line Item"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 5, 3, 5);
        c.anchor = GridBagConstraints.WEST;

        row(panel, c, 0, "Description:", descriptionField);
        row(panel, c, 1, "Unit price ($):", priceField);
        row(panel, c, 2, "Quantity:", quantityField);

        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        c.insets = new Insets(10, 5, 5, 5);
        panel.add(addButton, c);

        // push everything to the top of the panel
        c.gridy = 4;
        c.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), c);
        return panel;
    }

    private void row(JPanel panel, GridBagConstraints c, int y, String label, JTextField field)
    {
        c.gridx = 0;
        c.gridy = y;
        c.gridwidth = 1;
        c.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        panel.add(field, c);
    }

    // ---------- actions ----------

    private Address readAddress()
    {
        return new Address(nameField.getText().trim(), streetField.getText().trim(),
                cityField.getText().trim(), stateField.getText().trim(), zipField.getText().trim());
    }

    /** Validates the line item fields, adds the item to the invoice and refreshes the display. */
    private void addLineItem()
    {
        String description = descriptionField.getText().trim();
        if (description.isEmpty())
        {
            warn("Please enter a description.");
            descriptionField.requestFocus();
            return;
        }

        double price;
        try
        {
            price = Double.parseDouble(priceField.getText().trim());
        }
        catch (NumberFormatException e)
        {
            warn("The unit price must be a number such as 29.95.");
            priceField.requestFocus();
            return;
        }
        if (price < 0)
        {
            warn("The unit price cannot be negative.");
            priceField.requestFocus();
            return;
        }

        int quantity;
        try
        {
            quantity = Integer.parseInt(quantityField.getText().trim());
        }
        catch (NumberFormatException e)
        {
            warn("The quantity must be a whole number such as 3.");
            quantityField.requestFocus();
            return;
        }
        if (quantity < 1)
        {
            warn("The quantity must be at least 1.");
            quantityField.requestFocus();
            return;
        }

        invoice.add(new Product(description, price), quantity);
        descriptionField.setText("");
        priceField.setText("");
        quantityField.setText("");
        descriptionField.requestFocus();
        refresh();
    }

    /** Checks that the address is complete, then shows the invoice. */
    private void displayInvoice()
    {
        if (!readAddress().isComplete())
        {
            warn("Please fill in every part of the Bill To address.");
            return;
        }
        if (invoice.getItemCount() == 0)
        {
            warn("Please add at least one line item.");
            return;
        }
        refresh();
    }

    private void newInvoice()
    {
        invoice.clearItems();
        for (JTextField f : new JTextField[]{nameField, streetField, cityField, stateField, zipField,
                descriptionField, priceField, quantityField})
        {
            f.setText("");
        }
        refresh();
        nameField.requestFocus();
    }

    private void refresh()
    {
        invoice.setBillingAddress(readAddress());
        invoiceArea.setText(invoice.format());
        invoiceArea.setCaretPosition(0);
    }

    private void confirmQuit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?",
                "Quit", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }

    private void warn(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Check the Entry", JOptionPane.WARNING_MESSAGE);
    }
}
