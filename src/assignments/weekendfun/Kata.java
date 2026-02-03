package assignments.weekendfun;

import java.util.ArrayList;
public class Kata {
    
    public boolean isEven(int number){
        if (number % 2 == 0){
            return true;
        }
            return false;
    }    
        

    public boolean isPrimeNumber(int number){
        for(int count = 2; count <= number-1; count++){
            if(number % count == 0){
                return false;
            }
        } return true;
    
    }

    public int substract(int firstNumber, int secondNumber ){
     return Math.abs(firstNumber - secondNumber);
         
    }

    public float divide(int firstNumber, int secondNumber ){
     if (firstNumber == 0||secondNumber == 0){
        return 0;
     }
     return (firstNumber / secondNumber);
    }



    public ArrayList<Integer> factorOf(int number){

    ArrayList<Integer> factor = new ArrayList<>();
        for(int count= 1; count <= number;count++){
            if(number % count == 0){
              factor.add(count);
             }
        } 

        return factor;
      }




    public boolean isSquare(int number){
        for(int count = 0; count <= number; count++){
         if(number == count*count)
            return true;
        }
            return false;
    }

    public float squareOf(int number){
        return number * number;
    }
    

    public long factorialOf(int number){
    int factorial =1;
        for(int count = 1; count <= number; count++){
             factorial *= count;
        }
        return factorial;
    }

   

    public boolean isPalindrome(int number){
        int reverseNumber = 0;
        int originalNumber = number;
    
        while(number > 0){
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;
        
           if(originalNumber == reverseNumber){
                return true;
            }
            
        } return false;

    }

    
    


}
