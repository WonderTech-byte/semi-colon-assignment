package phasegate.day;

import java.util.Scanner;
public class FireDrill{
    public static void main(String...args){

        Scanner input = new Scanner(System.in);


         System.out.print("Enter number: ");
         int firstNumber = input.nextInt();

        System.out.print("Enter number: ");
        int secondNumber = input.nextInt();

           double sqareOfFirstNumber = Math.pow(firstNumber, 2);
           double sqareOfSecondNumber = Math.pow(secondNumber, 2);

            double sumOfSquares = sqareOfFirstNumber + sqareOfSecondNumber;
            double differencesOfSquare = sqareOfFirstNumber - sqareOfSecondNumber;

        System.out.println("Square of First Number: " + sqareOfFirstNumber);
        System.out.println("Square of Second Number: " + sqareOfSecondNumber);
        System.out.println("Sum of both Square: " + sumOfSquares);
        System.out.println("Differences of both Square: " + differencesOfSquare);
        
    }


}
