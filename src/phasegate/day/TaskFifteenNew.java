package phasegate.day;

import java.util.Scanner;
public class TaskFifteenNew{
    public static void main(String...args){
        
    Scanner input = new Scanner(System.in);

    System.out.print("Enter name of week: ");
    String day = input.nextLine().toLowerCase();
        switch (day){
            case "monday" ->System.out.println("Weekday");
            case "tuesday" -> System.out.println("Weekday");
            case "wednestday" -> System.out.println("Weekday");
            case "thursday" -> System.out.println("Weekday");
            case "friday" -> System.out.println("Weekday");
            case "saturday" -> System.out.println("Weekdend");
            case "sunday" -> System.out.println("Weekend");
            default ->System.out.println("Invalid Input");

        }
        
     
    
        
       
       
    }


}
