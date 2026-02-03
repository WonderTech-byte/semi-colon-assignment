package assignments.sundaytask;

import java.util.Scanner;
public class Circumference{
    public static void main(String[]arg){
        Scanner input = new Scanner(System.in);

    double PI = 3.14159;

    System.out.print("Enter a Radius Value: ");
    double radius = input.nextDouble();

    
    System.out.printf("PERIMETER IS %.2f%n", (PI * radius * 2)); 
    System.out.printf("DIAMETER IS %.2f%n", (radius * 2) ); 
    System.out.printf("AREA: %.2f%n", (PI * radius * radius)); 


    
    }

}
