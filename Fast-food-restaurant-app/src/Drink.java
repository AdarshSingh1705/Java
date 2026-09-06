public class Drink extends Item {

    private static final double SMALL_OFFSET =  -0.50;
    private static final double LARGE_OFFSET =  +1.00;

    public Drink(String name, double mediumPrice) {
        super("DRINK", name, mediumPrice, "MEDIUM");
    }

    public Drink(String name, double mediumPrice, String size) {
        super("DRINK", name, mediumPrice, size);
    }

    public void changeSize(String newSize) {
        setSize(newSize);
    }

    @Override
    public double getAdjustedPrice() {
        return switch (getSize()) {
            case "SMALL" -> getBasePrice() + SMALL_OFFSET;
            case "LARGE" -> getBasePrice() + LARGE_OFFSET;
            default      -> getBasePrice();
        };
    }

    @Override
    public void printItem() {
        printItem(getName(), getAdjustedPrice());
    }
}