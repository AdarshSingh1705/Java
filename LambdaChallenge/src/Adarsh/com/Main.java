package Adarsh.com;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Main {

    public static void main(String[] args) {

        Consumer<String> printWords = new Consumer<String>() {
            @Override
            public void accept(String s) {
                String[] partts = s.split(" ");
                for(String part : partts){
                    System.out.println(part);
                }
            }
        };

        Consumer<String> printWordsLambda = sentence ->{
            String[] parts = sentence.split(" ");
            for(String part : parts ){
                System.out.println(part);
            }
        };

        printWords.accept("Let's split this up into an arrays");
        System.out.println("-".repeat(12));
        printWordsLambda.accept("Let's split this string itno arrays");

        Consumer<String> printWordsForEach = sentence ->{
            String[] parts = sentence.split(" ");
            Arrays.asList(parts).forEach(s -> System.out.println(s));
        };

        printWordsForEach.accept("Let's split this up into an arrays");

        Consumer<String> printWordsConsice = sentence ->{
            Arrays.asList(sentence.split(" ")).forEach(s -> System.out.println(s));
        };
        System.out.println("=".repeat(12));
        printWordsForEach.accept("Let's split this up into an arrays");

        UnaryOperator<String> everySedondChar = source -> {

            StringBuilder returnVal = new StringBuilder();
            for(int i =0; i<source.length(); i++){
                if(i % 2 == 1){
                    returnVal.append(source.charAt(i));
                }
            }
            return  returnVal.toString();
        };
        System.out.println(everySedondChar.apply("1234567890"));

        String result = everySecondCharacter(everySedondChar, "1234567890");
        System.out.println(result);

        Supplier<String> iLoverJava = () -> "I Love Java";
        Supplier<String> iloverJava2 = ()-> { return "I love mySelf"; };

        System.out.println(iLoverJava.get());
        System.out.println(iloverJava2.get());

     }

    public static String everySecondChar(String source){

        StringBuilder returnVal = new StringBuilder();
        for(int i =0; i<source.length(); i++){
            if(i % 2 == 1){
                returnVal.append(source.charAt(i));
            }
        }
        return  returnVal.toString();
    }

    public static String everySecondCharacter(Function<String, String>func, String src){
        return func.apply(src);
    }

}
