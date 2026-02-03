package phasegate.day;

import java.util.Scanner;
public class TaskFour{
    public static void main(String...args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int number = input.nextInt();

        if(number > 0)System.out.println(number +" is a positive Number");
        else System.out.println(number +" is negative Number");
        
    }


}
