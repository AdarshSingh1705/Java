public class Main {

    public static void main(String[] args) {

        System.out.println("\n  MEAL 1 — Default Meal");
        MealOrder meal1 = new MealOrder();
        meal1.addBurgerToppings("Lettuce", "Tomato");
        meal1.setDrinkSize("Large");
        meal1.printItemizedList();

        System.out.println("\n  MEAL 2 — Custom Meal");
        MealOrder meal2 = new MealOrder("cheeseburger", "sprite", "onion rings");
        meal2.addBurgerToppings("Bacon", "Avocado", "Cheese");
        meal2.addBurgerToppings("Lettuce"); // will get rejected
        meal2.setDrinkSize("Small");
        meal2.printItemizedList();

        System.out.println("\n  MEAL 3 — Deluxe Meal");
        MealOrder meal3 = new MealOrder("deluxe", "water", "coleslaw");
        meal3.addBurgerToppings("Lettuce", "Tomato", "Cheese", "Bacon", "Avocado");
        meal3.addBurgerToppings("Mushrooms"); // will get rejected
        meal3.setDrinkSize("Large");
        meal3.printItemizedList();
    }
}
