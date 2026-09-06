public class DeluxeBurger extends Burger {

    private static final int DELUXE_MAX_TOPPINGS = 5;

    public DeluxeBurger(String name, double setPrice) {
        super(name, setPrice);
        extras = new Item[DELUXE_MAX_TOPPINGS];
    }

    @Override
    public double getExtraPrice(String toppingName) {
        return 0;
    }

    @Override
    public boolean addTopping(String toppingName) {
        if (toppingCount >= DELUXE_MAX_TOPPINGS) {
            System.out.printf(
                    "  [!] \"%s\" rejected — max %d toppings for %s%n",
                    toppingName, DELUXE_MAX_TOPPINGS, getName());
            return false;
        }
        extras[toppingCount] = new Item("TOPPING", toppingName,
                getExtraPrice(toppingName));
        toppingCount++;
        return true;
    }

    @Override
    public void printItemizedList() {
        printItem("BASE " + getName(), getBasePrice());
        for (int i = 0; i < toppingCount; i++) {
            printItem("  + " + extras[i].getRawName(), "(included)");
        }
    }

    @Override
    public boolean isAllInclusive() {
        return true;
    }
}