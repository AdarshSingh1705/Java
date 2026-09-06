package Adarsh.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;


class PlainOld{
    private static int last_id = 1;
    private int id;

    public PlainOld(){
        id = PlainOld.last_id++;
        System.out.println("Creatiung a PlainOld Object: id = "  + id);
    }
}

public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>(List.of(
                "Anna", "Bob", "Chuck", "Dev"
        ));

        list.forEach(System.out::println);

        calculator((a, b) -> a + b, 20 ,25);// lambda expression
        calculator(Integer::sum, 9, 32);  // Method referece
        calculator(Double::sum, 23.3, 23.4);

        Supplier<PlainOld> reference1 = PlainOld::new;
        PlainOld newPojo = reference1.get();

        System.out.println("Getting arrray");
        PlainOld[] pojo1 = seedArray(PlainOld::new, 10);

        calculator((s1, s2) -> s1.concat(s2), "Hello ", "Adarsh Singh");
        calculator(String::concat, "Hello", " Lala");

        BinaryOperator<String> b1 =  String::concat;
        BiFunction<String, String,String> b2 = String::concat;
        UnaryOperator<String> u1 = String::toUpperCase;

        System.out.println(b1.apply("Hello", "World"));
        System.out.println(b2.apply("Hello", "world"));
        System.out.println(u1.apply("Hello"));

        String result = "Hello".transform(u1);
        System.out.println("Result = " + result);

        Function<String, Boolean> f0 = String::isEmpty;
        boolean resultBoolean = result.transform(f0);
        System.out.println("Result = " +resultBoolean);

    }

    private static <T> void calculator(BinaryOperator<T> function, T value1, T value2){

        T result =function.apply(value1, value2);
        System.out.println("Result of operaiotn: " + result);
    }

    private static PlainOld[] seedArray(Supplier<PlainOld> reference, int count){

        PlainOld[] array = new PlainOld[count];
        Arrays.setAll(array, i -> reference.get());
        return array;
    }

}
