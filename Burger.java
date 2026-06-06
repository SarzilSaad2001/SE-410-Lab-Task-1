public class Burger extends FoodItem {
    private int numberOfPatties;

    public Burger() {
        super();
        System.out.println("Default Burger Constructor called.");
    }

    public Burger(int numberOfPatties, double price, String name) {
        super(price, name);
        this.numberOfPatties = numberOfPatties;
        System.out.println("Parameterized Burger Constructor called.");
    }
    
    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Number of Patties: " + numberOfPatties);
    }
}
