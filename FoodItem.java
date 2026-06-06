public class FoodItem {
    protected double price;
    protected String name;

    public FoodItem() {
        System.out.println("Default FoodItem Constructor called.");
    }
    
    public FoodItem(double price, String name) {
        this.price = price;
        this.name = name;
        System.out.println("Parameterized FoodItem Constructor called.");
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
