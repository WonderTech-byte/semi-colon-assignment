package assignments.sundaytask;

import java.util.Scanner;
public class CountOfNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
    boolean isTrue = true;
    int zeroCounter = 0;
    int positiveCounter = 0;
    int negativeCounter = 0;


    while(isTrue){
        System.out.print("Enter any number and enter 0 to stop: ");
        int number = input.nextInt();
    
        if(number > 0){
           positiveCounter++;
           
        }else if(number < 0){
            negativeCounter++;
        }else if(number == 0){
            zeroCounter++;
        }
         if(number == 0){isTrue = false;break;}
    

    }
     System.out.println("Numbers of Positive numbers: " + positiveCounter);
     System.out.println("Numbers of Negative numbers: " + negativeCounter);
     System.out.println("Numbers of Negative zeros: " + zeroCounter);


    }
}
