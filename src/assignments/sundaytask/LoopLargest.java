package assignments.sundaytask;

import java.util.Scanner;
public class LoopLargest {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
    
    boolean isTrue = true;
    int maxNumber = 0;
    int minNumber = 0;


    while(isTrue){
        System.out.print("Enter any number and enter 0 to stop: ");
        int number = input.nextInt();
    
        if(number > maxNumber){
            maxNumber = number;
           
        }else if(number < minNumber){
            minNumber = number;
        }
         if(number == 0){isTrue = false;break;}
    

    }
     System.out.println("Largest number is " + maxNumber);
     System.out.println("Smallest number is " + minNumber);


    }
}
