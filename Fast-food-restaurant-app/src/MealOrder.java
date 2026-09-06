public class MealOrder {

    private Burger   burger;
    private Drink    drink;
    private SideItem side;

    public MealOrder() {
        this("regular", "coke", "fries");
    }

    public MealOrder(String burgerType, String drinkType, String sideType) {
        if (burgerType.equalsIgnoreCase("deluxe")) {
            this.burger = new DeluxeBurger(burgerType, 8.50);
        } else {
            this.burger = new Burger(burgerType, 4.00);
        }
        this.drink = new Drink(drinkType, 1.50);
        this.side  = new SideItem(sideType, 1.50);
    }

    public void addBurgerToppings(String... toppingNames) {
        burger.addToppings(toppingNames);
    }

    public void setDrinkSize(String size) {
        drink.changeSize(size);
    }

    public double getTotalPrice() {
        if (burger.isAllInclusive()) {
            return burger.getAdjustedPrice();
        }
        return burger.getAdjustedPrice()
                + drink.getAdjustedPrice()
                + side.getAdjustedPrice();
    }

    public void printItemizedList() {
        System.out.println();
        burger.printItem();
        System.out.println();

        if (burger.isAllInclusive()) {
            Item.printItem(drink.getName(), "(included)");
            Item.printItem(side.getRawName(), "(included)");
        } else {
            drink.printItem();
            side.printItem();
        }

        System.out.println("=".repeat(35));
        Item.printItem("TOTAL DUE", getTotalPrice());
        System.out.println("=".repeat(35));
    }
}