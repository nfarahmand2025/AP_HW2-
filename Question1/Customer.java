public class Customer extends Person {

    private static int id_account = 1;

    private String customerId;
    private int loyaltyPoints;


    public Customer(String name, String phoneNumber) {
        super(name, phoneNumber);
        this.customerId = String.format("C%03d", id_account++);
        this.loyaltyPoints = 0;
    }

    public String getCustomerId() {
        return customerId;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void addLoyaltyPoints(long purchaseAmount) {
        if (purchaseAmount > 1_000_000) {
            loyaltyPoints += 2;
        } else if (purchaseAmount > 500_000) {
            loyaltyPoints += 1;
        }
    }

    public int getDiscount() {
        if (loyaltyPoints > 5) {
            return 10;
        } else if (loyaltyPoints > 3) {
            return 5;
        }
        return 0;
    }


    public String getInfo() {
        return "ID: " + customerId +
                ", Name: " + name +
                ", Phone: " + phoneNumber +
                ", Loyalty Points: " + loyaltyPoints;
    }
}
