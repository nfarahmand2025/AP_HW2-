public class Food extends MenuItem {
    private String spiceLevel;
    private int preparationTime;

    public Food(int itemId, String name, double price, String category,
                String spiceLevel, int preparationTime) {
            super(itemId, name, price, category);
        this.spiceLevel = spiceLevel;
        this.preparationTime = preparationTime;
    }


    public String getSpiceLevel() {
        return spiceLevel; }
    public void setSpiceLevel(String spiceLevel) {
        this.spiceLevel = spiceLevel; }

    public int getPreparationTime() {
        return preparationTime; }
    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime; }

    @Override
    public String getDetails() {
        return String.format("ID: %d, Name: %s, Price: %.0f, Category: %s, Spice: %s, Preparation Time: %dmin",
                getItemId(), getName(), getPrice(), getCategory(), spiceLevel, preparationTime);
     }
}
