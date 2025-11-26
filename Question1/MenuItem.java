public abstract class MenuItem {
    private int itemId;
    private String name;
    private double price;
    private String category;

    public MenuItem(int itemId, String name, double price, String category) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.category = category;
    }


    public int getItemId() {
        return itemId; }
    public String getName() {
        return name; }
    public double getPrice() {
        return price; }
    public String getCategory() {
        return category; }


    public void setItemId(int itemId) {
        this.itemId = itemId; }
    public void setName(String name) {
        this.name = name; }
    public void setPrice(double price) {
        this.price = price; }
    public void setCategory(String category) {
        this.category = category; }

    public abstract String getDetails();
}
