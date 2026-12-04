public class Sugar extends CoffeeDecorator {
    private final double price;

    public Sugar(Coffee coffee, double price) {
        super(coffee);
        this.price = price;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return super.getCost() + price;
    }
}

