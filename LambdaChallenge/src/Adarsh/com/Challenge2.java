package Adarsh.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Challenge2 {

    private static Random random = new Random();

    public static void main(String[] args) {

        String[] names = {"Anna", "Bob", "Fred", "Grey", "David"};

        Arrays.setAll(names, i -> names[i].toUpperCase());
        System.out.println("---> Treansoformed to uppercase");
        System.out.println(Arrays.toString(names));

        List<String> backedByArray = Arrays.asList(names);

        backedByArray.replaceAll(s -> s += " " + getRandomChar('A', 'D') + ".");
        System.out.println("---> Add random m,ioddl inital");
        System.out.println(Arrays.toString(names));

        backedByArray.replaceAll(s -> s += " " + getReverseName(s.split(" ")[0]));
        System.out.println("---> Add reversed name as last name");
        Arrays.asList(names).forEach(s -> System.out.println(s));

        List<String> newlist = new ArrayList<>(List.of(names));
//        newlist.removeIf(s -> s.substring(0, s.indexOf(" ")).equals(
//                s.substring(s.lastIndexOf(" ") + 1)
//        ));
        newlist.removeIf(s -> {
            String first = s.substring(0, s.indexOf(" "));
            String last = s.substring(s.lastIndexOf(" ")+1);
            return first.equals(last);
        });

        System.out.println("---> Remove names where first  = last" );
        newlist.forEach(s -> System.out.println(s));

    }

    public static char getRandomChar(char startChar, char endChar){
        return (char) random.nextInt((int)startChar, (int) endChar + 1);
    }

    private static String getReverseName(String firstName){
        return new StringBuilder(firstName).reverse().toString();
    }
}
