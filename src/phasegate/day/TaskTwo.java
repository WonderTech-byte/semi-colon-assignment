package phasegate.day;

import java.util.Scanner;
public class TaskTwo{
    public static void main(String...args){

        Scanner input = new Scanner(System.in);

        int counter= 0;
        int sum = 0;
        int largest = 0;
        double average = 1;
        int smallest = 0;
        int product = 1;
        while(counter < 3){
            System.out.print("Enter number: ");
            int number = input.nextInt();

            sum +=number;
            product *= number;
             smallest = sum;
            if(smallest > number)smallest = number;
            if(largest < number)largest = number;


           
            

            counter++;
         }
          average = (double) sum/3;
            
          System.out.println("Sum of numbers : " + sum);
          System.out.println("Average : " + average);
          System.out.println("Product : " + product);
          System.out.println("Smallest : " + smallest);
          System.out.println("largest : " + largest);
         
        
    }


}
