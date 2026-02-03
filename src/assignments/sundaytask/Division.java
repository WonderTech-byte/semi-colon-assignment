package assignments.sundaytask;

import java.util.Scanner;
public class Division{
    public static void main(String[]arg){
    Scanner input = new Scanner(System.in);

    System.out.print("Enter first Number: ");
    int number = input.nextInt();

    if(number % 3 == 0){
        System.out.println("Entered Number is divisible by 3");
    }else{
        System.out.println("Entered Number is not divisible by 3");    
    }

    

    
    }

}
