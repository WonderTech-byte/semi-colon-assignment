package firstpackage;

import java.util.Scanner;
public class EvenNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter any Number: ");
        int number = input.nextInt();

        if(number % 2 == 0){
            System.out.println(number + " is an Even Number");
        } 

        
    }
}
