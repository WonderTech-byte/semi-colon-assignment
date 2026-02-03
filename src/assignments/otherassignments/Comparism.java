package assignments.otherassignments;

import java.util.Scanner;
public class Comparism{
    public static void main(String[]args){

     Scanner input = new Scanner(System.in);

    System.out.print("Enter any Integer: ");
    int number = input.nextInt();
    
    int square = number * number;
    if(number == 100){
        System.out.printf("%d equal to %d%n", number, 100);
    }
    if(number != 100){
        System.out.printf("%d not equal %d%n", number, 100);
    }
    if(number < 100){
        System.out.printf("%d less than %d%n", number, 100);
    }
    if(number > 100){
        System.out.printf("%d greater than %d%n", number, 100);
    }
    if(square < 100){
        System.out.printf("%d less than %d%n", square, 100);
    }
    if(square >100){
        System.out.printf("%d greater than %d%n", square, 100);
    }
    if(square == 100){
        System.out.printf("%d is equal to %d%n", square, 100);
    }
    if(square != 100){
        System.out.printf("%d is xednot equal to %d%n", square, 100);
    }
    

    
   }

}
