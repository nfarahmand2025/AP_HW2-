public class Beverage extends MenuItem {
    private String size;
    private String temperature;

    public Beverage(int itemId, String name, double price, String category, String size, String temperature) {
        super(itemId, name, price, category);
        this.size = size;
        this.temperature = temperature;
    }


    public String getSize() {
        return size; }
    public void setSize(String size) {
        this.size = size; }

    public String getTemperature() {
        return temperature; }
    public void setTemperature(String temperature) {
        this.temperature = temperature; }

    @Override
    public String getDetails() {
        return String.format("ID: %d, Name: %s, Price: %.0f, Category: %s, Size: %s, Temperature: %s",
                getItemId(), getName(), getPrice(), getCategory(), size, temperature);
    }
}
