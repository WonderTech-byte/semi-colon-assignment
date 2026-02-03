package assignments.sundaytask;

import java.util.Scanner;
public class DoWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    int firstNumber = 0;
    int secondNumber = 0;
    int sum = 0;
    boolean decision = true;

    do{
        System.out.print("Enter first Number: ");
        firstNumber = input.nextInt();
    
        System.out.print("Enter second Number: ");
        secondNumber = input.nextInt();
        
        sum = firstNumber + secondNumber;
        System.out.println("The sum of " + firstNumber + " and " + secondNumber + " is " + sum);

        System.out.print("do you still want to continue (0 to stop and 1 continue): ");
        int continueSum = input.nextInt();
        
        
        if(continueSum == 0){ decision = false; break;}
    }while(decision);




    }
}
