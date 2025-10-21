import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class InvoiceGUI extends JFrame {
    private JTextField tfTitle = new JTextField(20);
    private JTextField tfCustName = new JTextField(20);
    private JTextField tfStreet = new JTextField(20);
    private JTextField tfCity = new JTextField(12);
    private JTextField tfState = new JTextField(4);
    private JTextField tfZip = new JTextField(8);

    private JTextField tfProdName = new JTextField(16);
    private JTextField tfUnitPrice = new JTextField(8);
    private JTextField tfQty = new JTextField(6);

    private JTextArea output = new JTextArea(18, 60);
    private Invoice current;

    public InvoiceGUI() {
        setTitle("Lab07A Invoice");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel cust = new JPanel(new GridLayout(0, 2, 6, 6));
        cust.setBorder(BorderFactory.createTitledBorder("Invoice / Customer"));
        cust.add(new JLabel("Invoice Title"));
        cust.add(tfTitle);
        cust.add(new JLabel("Customer Name"));
        cust.add(tfCustName);
        cust.add(new JLabel("Street"));
        cust.add(tfStreet);
        cust.add(new JLabel("City"));
        cust.add(tfCity);
        cust.add(new JLabel("State"));
        cust.add(tfState);
        cust.add(new JLabel("Zip"));
        cust.add(tfZip);

        JPanel item = new JPanel(new GridLayout(0, 2, 6, 6));
        item.setBorder(BorderFactory.createTitledBorder("Add Line Item"));
        item.add(new JLabel("Product Name"));
        item.add(tfProdName);
        item.add(new JLabel("Unit Price"));
        item.add(tfUnitPrice);
        item.add(new JLabel("Quantity"));
        item.add(tfQty);

        JButton btnStart = new JButton("Start Invoice");
        JButton btnAdd = new JButton("Add Line Item");
        JButton btnShow = new JButton("Show Invoice");

        JPanel buttons = new JPanel();
        buttons.add(btnStart);
        buttons.add(btnAdd);
        buttons.add(btnShow);

        JPanel north = new JPanel(new BorderLayout(6, 6));
        north.add(cust, BorderLayout.NORTH);
        north.add(item, BorderLayout.CENTER);
        north.add(buttons, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(output);

        getContentPane().setLayout(new BorderLayout(6, 6));
        getContentPane().add(north, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);

        btnStart.addActionListener(e -> {
            String title = tfTitle.getText().trim();
            String name = tfCustName.getText().trim();
            Address addr = new Address(tfStreet.getText().trim(),
                    tfCity.getText().trim(),
                    tfState.getText().trim(),
                    tfZip.getText().trim());
            Customer custObj = new Customer(name, addr);
            current = new Invoice(title, custObj);
            output.setText("");
        });

        btnAdd.addActionListener(e -> {
            if (current == null) return;
            String pn = tfProdName.getText().trim();
            BigDecimal price = new BigDecimal(tfUnitPrice.getText().trim());
            int q = Integer.parseInt(tfQty.getText().trim());
            Product p = new Product(pn, price);
            LineItem li = new LineItem(p, q);
            current.addItem(li);
            tfProdName.setText("");
            tfUnitPrice.setText("");
            tfQty.setText("");
        });

        btnShow.addActionListener(e -> {
            if (current == null) return;
            output.setText(current.format());
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
