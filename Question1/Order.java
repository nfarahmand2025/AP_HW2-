import java.util.ArrayList;

public class Order {


    private static int nextOrderId = 1;

    private final String orderId;
    private final Customer customer;         // فقط خواندنی
    private final ArrayList<MenuItem> items; // دستکاری فقط از طریق متد addItem
    private long totalAmount;                // فقط از calculateTotal تغییر می‌کند


    public Order(Customer customer) {
        this.orderId = String.format("O%03d", nextOrderId++);
        this.customer = customer;
        this.items = new ArrayList<>();
        this.totalAmount = 0;
    }


    public void addItem(MenuItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public long calculateTotal() {
        long sum = 0;

        for (MenuItem item : items) {
            sum += (long) item.getPrice();
        }

        customer.addLoyaltyPoints(sum);

        int discountPercent = customer.getDiscount();
        long discountAmount = (sum * discountPercent) / 100;

        totalAmount = sum - discountAmount;
        return totalAmount;
    }

    public String getOrderSummary() {
        StringBuilder sb = new StringBuilder();

        sb.append(
                String.format("Order ID: %s, Customer: %s, Total Amount: %d\nItems: ", orderId, customer.getName(), totalAmount));

        for (int i = 0; i < items.size(); i++) {
            sb.append(items.get(i).getName());
            if (i < items.size() - 1) sb.append(" - ");
        }

        return sb.toString();
    }


    public String getOrderId() {

        return orderId;
    }

    public Customer getCustomer() {

        return customer;
    }

    public long getTotalAmount()
    {
        return totalAmount;
    }

    // برگرداندن یک نسخه کپی از لیست برای جلوگیری از تغییر مستقیم
    public ArrayList<MenuItem> getItems() {
        return new ArrayList<>(items);
    }
}
