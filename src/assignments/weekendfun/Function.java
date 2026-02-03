package assignments.weekendfun;

import java.util.ArrayList;
import java.util.Scanner;
public class Function {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        Kata kata = new Kata();
        boolean isEven = kata.isEven(3);
        boolean isPrime = kata.isPrimeNumber(49);
        int subtraction = kata.substract(3, 5);
        float division = kata.divide(6, 3);
        boolean isSquare = kata.isSquare(37);
        long factorial = kata.factorialOf(5);
        boolean palindrome = kata.isPalindrome(211);
        ArrayList<Integer> factor = kata.factorOf(100);

        System.out.println(factor);
    


    }
}
