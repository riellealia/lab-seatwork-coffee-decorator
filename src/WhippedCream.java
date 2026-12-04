public class WhippedCream extends CoffeeDecorator {
    private final double price;

    public WhippedCream(Coffee coffee, double price) {
        super(coffee);
        this.price = price;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return super.getCost() + price;
    }
}

