package assignments.sundaytask;

import java.util.Scanner;
public class PrimeNumbers {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
    
       System.out.print("Enter number:  ");
       int number = input.nextInt();
       int count =0;

       if(number <= 1)System.out.println("Not a prime number");
       
            for(count = 2; count <= number/2; count++){

                if(number % count == 0){
                    System.out.println(number + " this is not a prime number");
                    ;
                }else if(number % count != 0){ System.out.println(number + " this is a prime number"); break;}
             }
           

    
    }
}
