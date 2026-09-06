package Adarsh.com.Sets_and_Maps.Contact_Challenge;

import java.util.*;

public class TreeSetMain {

    public static void main(String[] args) {

        List<Contact> phones = ContactData.getData("phone");
        List<Contact> emails = ContactData.getData("email");

        Comparator<Contact> mySort = Comparator.comparing(Contact::getName);
        NavigableSet<Contact> sorted = new TreeSet<>(mySort);
        sorted.addAll(phones);
        sorted.forEach(System.out::println);

        NavigableSet<String> justNames = new TreeSet<>();
        phones.forEach(c -> justNames.add(c.getName()));
        System.out.println(justNames);

        NavigableSet<Contact> fullSet = new TreeSet<>(sorted);
        fullSet.addAll(emails);
        fullSet.forEach(System.out::println);


        List<Contact> fullList = new ArrayList<>(phones);
        fullList.addAll(emails);
        fullList.sort(sorted.comparator());
        System.out.println("-".repeat(23));
        fullSet.forEach(System.out::println);

        Contact min = Collections.min(fullSet, fullSet.comparator());
        Contact max = Collections.max(fullSet, fullSet.comparator());

        Contact first = fullSet.first();
        Contact last = fullSet.last();

        System.out.println("-".repeat(30));
        System.out.printf("min = %s, first = %s %n", min.getName(), first.getName());
        System.out.printf("Max = %s, last = %s %n", max.getName(), last.getName());
        System.out.println("-".repeat(33));

        NavigableSet<Contact> copiedSet = new TreeSet<>(fullSet);
        System.out.println("First element= " + copiedSet.pollFirst());
        System.out.println("Last element= " + copiedSet.pollLast());
        copiedSet.forEach(System.out::println);
        System.out.println("-".repeat(33));

        Contact daffy = new Contact("Daffy Duck");
        Contact daisy = new Contact("Dasiy Duck");
        Contact snoopy = new Contact("Snoopy");
        Contact archie = new Contact("Archie");

        for(Contact c : List.of(daffy, daisy, first, archie)){
            System.out.printf("floor(%s)=%s%n", c.getName(), fullSet.floor(c));
            System.out.printf("lower(%s)=%s%n", c.getName(), fullSet.lower(c));
        }
        System.out.println("-".repeat(22));

        NavigableSet<Contact>  descendingSet = fullSet.descendingSet();
        descendingSet.forEach(System.out::println);
        System.out.println("--------------------------------");

        Contact lastContact = descendingSet.pollLast();
        System.out.println("Removed "+ lastContact);
        descendingSet.forEach(System.out::println);
        System.out.println("-----------------------------");
        fullSet.forEach(System.out::println);
        System.out.println("-----------------------------");

        Contact marion = new Contact("Maid Marion");
        var headSet = fullSet.headSet(marion, true);
        headSet.forEach(System.out::println);
        System.out.println("-----=-=-=====================");

        var tailSet = fullSet.tailSet(marion, false);
        tailSet.forEach(System.out::println);
        System.out.println("-----=-=-=====================");

        Contact linus = new Contact("Linus Van Pelt");
        var subset = fullSet.subSet(
                 linus,false,  marion, true);
        subset.forEach(System.out::println);

    }
}
