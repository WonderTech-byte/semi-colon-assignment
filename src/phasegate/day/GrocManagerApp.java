package phasegate.day;

import java.util.Scanner;
import java.util.ArrayList;
public class GrocManagerApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> items = new ArrayList<>();

        System.out.println("*********************");
        String menu = """
                
                1. Add item;
                2. Remove item;
                3. Show all available items;
                """;
        System.out.println("**********************");

        int choice = -1;
        while (choice != 0) {
            System.out.print(menu + "Enter your choice of task to perform: ");
            choice = input.nextInt();


            switch (choice) {
                case (1) -> {
                    System.out.println("Enter the items you want to add:");
                    String addedItems = input.nextLine();
                    items.add(addedItems);
                    System.out.println(addedItems + " added successfully");
                    break;
                }

                case (2) -> {
                    System.out.print("Enter the item you want to remove: ");
                    String itemsToRemove = input.next();
                    items.remove(itemsToRemove);
                    System.out.print(itemsToRemove + "removed successfully!");
                    break;
                }

            }

        }
    }

}