public class Pizza extends FoodItem {
    private String size;

    public Pizza() {
        super();
        System.out.println("Default Pizza Constructor called.");
    }

    public Pizza(String size, double price, String name) {
        super(price, name);
        this.size = size;
        System.out.println("Parameterized Pizza Constructor called.");
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Size: " + size);
    }
}
