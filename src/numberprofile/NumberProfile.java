package numberprofile;

import java.util.ArrayList;

public class NumberProfile {

    static void main(String[] args) {

        getNumberProfileOf(20);
    }


    public static boolean isPrime(int number) {
        for (int counter = 2; counter < number / 2; counter++) {
            if (number % counter == 0) return false;
        }
        return true;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public boolean isSquare(int number) {
        for (int count = 0; count <= number; count++) {
            if (number == count * count)
                return true;
        }
        return false;
    }


    public static boolean isPalindrome(int number) {
        int reverseNumber = 0;
        int originalNumber = number;

        while (number > 0) {
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number / 10;

            if (originalNumber == reverseNumber) {
                return true;
            }

        }
        return false;

    }

    public static boolean isArmstrong(int number) {

        int originalNumber = number;
        int cube = 1;
        int reverseNumber = 0;
        int newTotal = 0;
        int lastDigit = 0;

        while (number > 0) {
            lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number / 10;

            cube = lastDigit * lastDigit * lastDigit;
            newTotal += cube;
        }
        if (originalNumber == newTotal) return true;

        return false;
    }

    public static boolean isStrongNumber(int number) {
        int savedNUmber = number;
        int lastDigit;
        int sum = 0;
        int factorial = 1;
        ArrayList<Integer> digit = new ArrayList<>();

        while (number > 0) {
            lastDigit = number % 10;
            number = number / 10;
            digit.add(lastDigit);
        }

        for (int index = 0; index < digit.size(); index++) {
            for (int count = 1; count <= digit.get(index); count++) {
                factorial *= count;
            }
            sum += factorial;
            factorial = 1;
        }
        return sum == savedNUmber;
    }


    public static boolean isNiven(int number) {
        int originalNumber = number;
        int sumOfDigit = 0;
        while (number > 0) {
            int reverseNumber = 0;
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number / 10;
            sumOfDigit += lastDigit;

        }
        return originalNumber % sumOfDigit == 0;
    }

    public static boolean isSpyNumber(int number) {
        int originalNumber = number;
        int sumOfDigit = 0;
        int productOfDigit = 1;

        while (number > 0) {
            int reverseNumber = 0;
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number / 10;
            sumOfDigit += lastDigit;
            productOfDigit *= lastDigit;

        }
        return productOfDigit == sumOfDigit;

    }


    public static boolean isPerfectSquare(int number) {

        for (int index = 0; index <= (number / 2); index++) {
            if(Math.pow(index, 2) == number) return true;
        }
        return   false;
    }



    public static boolean isCube(int number) {

        for (int index = 0; index <= (number / 2); index++) {
            if(Math.pow(index, 3) == number) return true;
        }
        return   false;
    }

    public static void divisors(int number) {
        System.out.print("divisors: ");
        for (int index = 1; index <= number; index++) {
            if (number % index == 0) System.out.print(index + " ");
        }
        print("");
    }

    public static void primeFactorization(int number) {
        System.out.print("Prime Factors: ");
        for (int index = 2; index <= number; index++) {
            while (number % index == 0) {
                System.out.print(index + " ");
                number /= index;
            }
        }print("");
    }

    public static int sumOfDivisors(int number) {
        int sum = 0;
        for (int index = 1; index < number; index++) {
            if (number % index == 0) sum += index;
        }
        return sum;
    }

    public static String perfectAbundantDeficient(int number) {
        int sum = sumOfDivisors(number);

        if (sum == number) return "Perfect";
        if (sum > number) return "Abundant";
        return "Deficient";
    }

    public static int digitalSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static long factorial(int number) {
        long result = 1;

        for (int index = 1; index <= number; index++) {
            result *= index;
        }
        return result;
    }

    public static String binary(int number) {
        return Integer.toBinaryString(number);
    }

    public static String octal(int number) {
        return Integer.toOctalString(number);
    }

    public static String hexadecimal(int number) {
        return Integer.toHexString(number);
    }

    public static boolean isTriangular(int number) {
        int sum = 0;
        int nextNumber = 1;
        while (sum < number) {
            sum += nextNumber;
            nextNumber++;
        }
        return sum == number;
    }

    public static boolean isFibonacci(int number) {
        int firstNumber = 0, nextNumber = 1;

        while (nextNumber < number) {
            int temp = firstNumber + nextNumber;
            firstNumber = nextNumber;
            nextNumber = temp;
        }

        return number == nextNumber || number == 0;
    }

    public static void getNumberProfileOf(int number) {
        print("Number Profile for "+ number);
        if(number > -1)print(number +" is a whole number");
        if(number > 1)print(number + "is a natural number");
        if(isPrime(number))print(number + " :is a PrimeNumber"); else print(number + " :is a composite Number");
        if(isCube(number))print(number + " :is a Cube");
        if(isPerfectSquare(number))print(number + " :is a perfect Square");
        if(isEven(number))print(number +" :is an Even Number") ;else print(number +" :is an Odd number");
        if(isSpyNumber(number)) print(number + " :is a spy Number");
        if(isStrongNumber(number)) print(number + " :is a Strong Number");
        if(isPalindrome(number)) print(number + " :is a Palindrome");
        if(isNiven(number))print(number + " :is a Niven");
        if(isArmstrong(number))print(number + " :is an Armstrong number");
        divisors(number);
        primeFactorization(number);
        print(number + " is a " + perfectAbundantDeficient(number)+ " number");
        print(number + " digital sum is " + digitalSum(number));
        print("Factorial : " + factorial(number));
        print("Binary : " + binary(number));
        print("Octal : " + octal(number));
        print("Hexadecimal : " + hexadecimal(number));
        if(isTriangular(number))print(number + " :is a Triangular Number");
        if(isFibonacci(number))print(number + " :is a Fibonacci Number");



    }

    public static void print(String message){
        System.out.println(message);
    }

}