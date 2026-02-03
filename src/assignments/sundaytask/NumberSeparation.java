package assignments.sundaytask;

import java.util.Scanner;
public class NumberSeparation{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter 5 digits Number: ");
        int number = input.nextInt();

        int lastDigit1 = number % 10;
        int newNumber = number / 10;
        number = newNumber;

        int lastDigit2 = number % 10;
        newNumber = number / 10;
        number = newNumber;

        int lastDigit3 = number % 10;
        newNumber = number / 10;
        number = newNumber; 

        int lastDigit4 = number % 10;
        newNumber = number / 10;
        number = newNumber;

        int lastDigit5 = number % 10;
        newNumber = number / 10;
        number = newNumber;
       

        System.out.printf("%d   %d   %d   %d  %d%n", lastDigit5, lastDigit4, lastDigit3, lastDigit2, lastDigit1);

    
        
        


    }
}
