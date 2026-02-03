package assignments.sundaytask;

import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


    System.out.print("Enter any positive Integer: ");
    int number = input.nextInt();
    int counter = 0;

    for(counter = 2; counter <= number/2; counter++){
             
       int remainder = number % counter; 
            if(remainder ==0){
               /// if()
                    
                System.out.println("this is not  prime number");
                break;
            
             }
             else if (remainder != 0){ System.out.println("this is a prime number");break;}
    }
      


    
    }
}
