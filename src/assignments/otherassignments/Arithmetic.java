package assignments.otherassignments;

import java.util.Scanner;
public class Arithmetic{
    public static void main(String[]arg){

    Scanner input = new Scanner(System.in);

    System.out.print("Enter First Integer: ");
    int firstNumber = input.nextInt();
    
    System.out.print("Enter Second Integer: ");
    int secondNumber = input.nextInt();

    int sumOfSquare = firstNumber * firstNumber + secondNumber * secondNumber;
    int differences = firstNumber * firstNumber  - secondNumber * secondNumber;
    
    System.out.println("The sum of the square of the 2 Numbers are " + sumOfSquare);
    System.out.println("The differences of the square of 2 the 2  Numbers are " + differences);
    }
}
