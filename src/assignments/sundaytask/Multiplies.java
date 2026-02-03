package assignments.sundaytask;

import java.util.Scanner;
public class Multiplies{
    public static void main(String[]arg){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first Number: ");
        int firstNum = input.nextInt();
        int firstNumTripple = firstNum * 3;

        System.out.print("Enter second Number: ");
        int secondNum = input.nextInt();
        int secondNumDouble = secondNum * 2;
    
         if( firstNumTripple % secondNumDouble == 0){
             System.out.println("The Tripple of the Fist Number is a multiple of Double the Second Number");
          }
          else{
             System.out.println("The Tripple of the Fist Number is NOT a multiple of Double the Second Number");
   
    }











    }
}
