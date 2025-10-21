import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String title;
    private Customer customer;
    private List<LineItem> items = new ArrayList<>();

    public Invoice(String title, Customer customer) {
        this.title = title;
        this.customer = customer;
    }

    public void addItem(LineItem item) {
        items.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal sum = BigDecimal.ZERO;
        for (LineItem li : items) {
            sum = sum.add(li.getLineTotal());
        }
        return sum;
    }

    public String format() {
        String nl = System.lineSeparator();
        StringBuilder sb = new StringBuilder();
        sb.append(title).append(nl);
        sb.append("--------------------------------------------------").append(nl);
        sb.append("Customer: ").append(customer.getName()).append(nl);
        sb.append(customer.getAddress().toMultiLine()).append(nl);
        sb.append("--------------------------------------------------").append(nl);
        sb.append(String.format("%-22s %8s %12s %12s", "Product", "Qty", "Unit Price", "Line Total")).append(nl);
        sb.append("--------------------------------------------------").append(nl);
        for (LineItem li : items) {
            String name = li.getProduct().getName();
            String qty = String.valueOf(li.getQuantity());
            String unit = li.getProduct().getUnitPrice().toString();
            String lt = li.getLineTotal().toString();
            sb.append(String.format("%-22s %8s %12s %12s", name, qty, unit, lt)).append(nl);
        }
        sb.append("--------------------------------------------------").append(nl);
        sb.append(String.format("%-22s %8s %12s %12s", "", "", "TOTAL:", getTotal().toString())).append(nl);
        return sb.toString();
    }
}
