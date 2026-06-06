public class Start {
    public static void main(String[] args) {
        System.out.println("--- Creating Burger ---");
        Burger myBurger = new Burger(2, 450.0, "Double Cheese Burger");
        myBurger.showDetails();

        System.out.println("\n--- Creating Pizza ---");

        Pizza myPizza = new Pizza("Large", 1200.0, "Chicken Classic");
        myPizza.showDetails();
    }
}
