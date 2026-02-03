package assignments.sundaytask;

import java.util.Scanner;
public class Exponential {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

    System.out.print("Enter you first number: ");
    int firstNumber = input.nextInt();

    System.out.print("Enter second Number: ");
    int secondNumber = input.nextInt();

    int exponential = firstNumber;


    for(int counter = 2; counter <= secondNumber; counter++){
       exponential *= firstNumber;
    System.out.println(counter + " " + exponential);
    
    }System.out.println(firstNumber + " raise to the power of " + secondNumber + " is " + exponential);        


    }
}
