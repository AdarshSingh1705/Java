package dev.lpa;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

public class Main {

    record Person (String firstName, String lastName){

        @Override
        public String toString() {
            return firstName+ " " + lastName;
        }
    }

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(Arrays.asList(
                new Main.Person("Adarsh", "Singh"),
                new Main.Person("Rohit", "Mad"),
                new Main.Person("Pradeep", "Singh")
        ));

        // using anonymous class
        var compatorLastName = new Comparator<Person>(){

            @Override
            public int compare(Person o1, Person o2){
                return o1.lastName().compareTo(o2.lastName());
            }
        };

        people.sort((o1, o2) -> o1.lastName().compareTo(o2.lastName()));
        System.out.println(people);

        interface EnhancedComparator<T> extends Comparator<T> {

            int secondLevel(T o1, T o2);
        }

        var comparatorMixed = new EnhancedComparator<Person>(){

            @Override
            public int compare(Person o1, Person o2){
                int result = o1.lastName().compareTo(o2.lastName());
                return (result == 0) ? secondLevel(o1, o2) : result;
            }

            @Override
            public int secondLevel(Person o1, Person o2) {
                return o1.firstName().compareTo(o2.firstName());
            }
        };
        people.sort(comparatorMixed);
        System.out.println(people);

        int result = calculator((a, b) -> a + b, 5, 2);
        var result2 = calculator((a,b)
                -> a.toUpperCase()+ " "+ b.toUpperCase(), "Adarsh", "Singh");

        var coords = Arrays.asList(
                new double[]{45.1324, -95.1234},
                new double[]{23.7564, -43.12354},
                new double[]{65.3465, -56.2354}
        );
        coords.forEach(s -> System.out.println(Arrays.toString(s)));

        BiConsumer<Double, Double> p1 = (lat, lng) ->
                System.out.printf("[ lat: %.3f lng:%.3f] %n", lat, lng);

        var firstPoint = coords.get(0);
        processPoint(firstPoint[0], firstPoint[1], p1);

        System.out.println("-".repeat(23));
        coords.forEach(s -> processPoint(s[0], s[1], p1));

        System.out.println("=".repeat(23));
        List<String> list = new ArrayList<>(Arrays.asList(
                "Alpha", "Chalie", "Bravo", "Calro", "Santro"));
        list.removeIf(s -> s.equalsIgnoreCase("bravo"));

        list.addAll(List.of("echo", "easy", "earnest"));
        list.removeIf(s -> s.startsWith("ea"));
        list.forEach(s -> System.out.println(s));

        list.replaceAll(s -> s.charAt(0) + "- " + s.toUpperCase());
        System.out.println("-".repeat(23));
        list.forEach(s -> System.out.println(s));

        String[] emptyString = new String[10];
        System.out.println(Arrays.toString(emptyString));
        Arrays.fill(emptyString, "");
        System.out.println(Arrays.toString(emptyString));

        Arrays.setAll(emptyString, (i) -> " " + (i+1) + ". ");
        System.out.println(Arrays.toString(emptyString));

        Arrays.setAll(emptyString, (i) -> " " + (i+1) + ". "
                + switch (i) {
                    case 0 -> "one";
                    case 1 -> "Two";
                    case 2 -> "Three";
                    default -> "";
                }
        );
        System.out.println(Arrays.toString(emptyString));

        String[] names = {"Anna", "modi", "yogi", "Lewis", "Carlo", "maxi"};
        String[] randomList = randomlySelectedValues(15, names,
                () -> new Random().nextInt(0, names.length));
        System.out.println(Arrays.asList(randomList));
    }

    public static <T> T calculator(BinaryOperator<T> function, T value1, T value2) {
        T result = function.apply(value1, value2);
        System.out.println("Result of operation: " + result);
        return result;
    }

    public static <T> void processPoint(T t1, T t2, BiConsumer<T, T>consumer){
        consumer.accept(t1, t2);
    }

    public static String[] randomlySelectedValues(int count,
                                                  String[] values,
                                                  Supplier<Integer> s){
        String[] selectedValues = new String[count];
        for(int i=0; i<count; i++){
            selectedValues[i] = values[s.get()];
        }
        return selectedValues;
    }

}