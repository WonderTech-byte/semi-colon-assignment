package firedrill;

public class Addition{
    public static void main(String...args){

    
    int sumOf = sumOf(6,2,4,1,7,8);
    int sumOfDigit = sumOfDigit(624178);
    int reverseOf = reverseOf(12301);
    boolean armStrong = isArmStrong(153);
    boolean niven = isNiven(21);  
    boolean spyNumber = isSpyNumber(123);  

    System.out.println(armStrong);

 
    
    }


    public static int sumOf(int...number){

    int sum = 0;
        for(int numbers: number){
        sum += numbers;
        }
        return sum;    
    }


    public static int sumOfDigit(int number){
        int sumOfDigit = 0;
        while(number > 0){
            int reverseNumber = 0;
                
            
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;
            sumOfDigit += lastDigit;
             
        } return sumOfDigit;

    }
  
    public static int reverseOf(int number){
        int reverseNumber = 0;
        int originalNumber = number;
      
    
        while(number > 0){
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;        
            
        } return reverseNumber;
    
    } 

    public static boolean isArmStrong(int number){
        int originalNumber = number;
        int cube = 1;
        int reverseNumber = 0;
        int newTotal = 0;
        int counter = 1;
        int lastDigit = 0;
        while(number > 0){
            lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;  

             cube = cubeOf(lastDigit); 
             newTotal += cube;   
              
        } 
           
            if(newTotal == originalNumber) return true;
           return false;  
   
    }

    public static int cubeOf(int number){
    int cube = 1;
        for(int count = 1; count <= 3; count++){ 
                  cube *= number;
              }   return cube;
   }
    

    public static boolean isNiven(int number){
         int originalNumber = number;
         int sumOfDigit = 0;
        while(number > 0){
            int reverseNumber = 0;
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;
            sumOfDigit += lastDigit;
             
        } if(originalNumber % sumOfDigit == 0)return true;
        return false;
    }

    public static boolean isSpyNumber(int number){
         int originalNumber = number;
         int sumOfDigit = 0;
         int productOfDigit = 1;

        while(number > 0){
            int reverseNumber = 0;
            int lastDigit = number % 10;
            reverseNumber = reverseNumber * 10 + lastDigit;
            number = number /10;
            sumOfDigit += lastDigit;
            productOfDigit *= lastDigit;
            
             
        } if(productOfDigit == sumOfDigit)return true;
        return false;

    }


}
