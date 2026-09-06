public class Burger extends Item {

    protected static final int MAX_TOPPINGS = 3;
    protected Item[] extras;
    protected int    toppingCount = 0;

    public Burger(String name, double price) {
        super("BURGER", name, price);
        extras = new Item[MAX_TOPPINGS];
    }

    @Override
    public String getName() {
        return getRawName() + " BURGER";
    }

    public double getExtraPrice(String toppingName) {
        return switch (toppingName.toUpperCase()) {
            case "AVOCADO", "CHEESE"       -> 1.00;
            case "CORN"                    -> 0.5;
            case "BACON", "HAM", "SALAMI"  -> 1.50;
            default                        -> 0.50;
        };
    }

    public boolean addTopping(String toppingName) {
        if (toppingCount >= MAX_TOPPINGS) {
            System.out.printf(
                    "  [!] \"%s\" rejected — max %d toppings reached for %s%n",
                    toppingName, MAX_TOPPINGS, getName());
            return false;
        }
        extras[toppingCount] = new Item("TOPPING", toppingName,
                getExtraPrice(toppingName));
        toppingCount++;
        return true;
    }

    public void addToppings(String... toppingNames) {
        for (String topping : toppingNames) {
            addTopping(topping);
        }
    }

    public double getToppingsCost() {
        double total = 0;
        for (int i = 0; i < toppingCount; i++) {
            total += extras[i].getAdjustedPrice();
        }
        return total;
    }

    @Override
    public double getAdjustedPrice() {
        return getBasePrice() + getToppingsCost();
    }

    public void printItemizedList() {
        printItem("BASE " + getName(), getBasePrice());
        for (int i = 0; i < toppingCount; i++) {
            printItem("  + " + extras[i].getRawName(),
                    extras[i].getAdjustedPrice());
        }
    }

    @Override
    public void printItem() {
        printItemizedList();
        System.out.println("-".repeat(35));
        printItem(getName() + " TOTAL", getAdjustedPrice());
    }

    public boolean isAllInclusive() {
        return false;
    }
}