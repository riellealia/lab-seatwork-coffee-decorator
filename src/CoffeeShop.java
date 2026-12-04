public class CoffeeShop {
    public static void main(String[] args) {
        Coffee order = new CaramelSyrup(new Milk(new BlackCoffee()));

        System.out.println("Order: " + order.getDescription());
        System.out.printf("Cost: \u20B1%.2f%n", order.getCost());
    }
}

