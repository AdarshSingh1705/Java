package dev.lpa;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        boolean flag = true;
        ArrayList<String> groceries = new ArrayList<>();
        while (flag){
            printActions();
            switch (Integer.parseInt(scanner.nextLine())){
                case 1 -> addItems(groceries);
                case 2 -> removeItems(groceries);
                default -> flag = false;
            }
            groceries.sort(Comparator.naturalOrder());
            System.out.println(groceries);
        }
    }

    private static void addItems(ArrayList<String> gorceries){
        System.out.println("AddItem(s) [Seperated items by comma]: ");
        String[] items = scanner.nextLine().split(",");

        for(String i : items){
            String trimmed = i.trim();
            if(gorceries.indexOf(trimmed) > 0){
                gorceries.add(trimmed);
            }
        }
    }

    private static void removeItems(ArrayList<String> gorceries){
        System.out.println("Remove items(s) [Seperated items by comma]: ");
        String[] items = scanner.nextLine().split(", ");
        for (String i : items){
            String trimmed = i.trim();
            gorceries.remove(trimmed);
        }
    }

    private static void printActions(){

        String textBlock = """
                Available actions: 
                0 - to shutdown.
                1 - to add items into list (comma delimited list).
                2 - to remove items from list ( comma delimited list).
                    
                    Enter a number fro which action you want to do: """;
        System.out.println(textBlock);
    }
}
