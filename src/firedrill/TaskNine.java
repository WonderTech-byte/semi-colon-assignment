package firedrill;

public class TaskNine{
    public static void main(String...args){
        
 int firstFactor = 1;
 int secondFactor = 1;  
 int number = 0;
 int multiple = 1;
 int sumOfFirstMultiple =0;
 int sumOfSecondMultiple =0;
    for(int counter = 1; counter <=5; counter++){
        for(number = 1; number <= 10; number++){          
            if(number % 4 == 0 && number == 4){
              multiple =number; 
            }
        
        }  
         firstFactor *= multiple; 
          sumOfFirstMultiple  += firstFactor;
            
        
     } 
    

        for(int counter = 1; counter <=5; counter++){
            for(number = 1; number <= 10; number++){          
                if(number % 4 == 0 && number !=4){
                    multiple = number;
                   secondFactor *= multiple;
                  }
                
                }
                 
               sumOfSecondMultiple  += secondFactor;
        }
 int sumOfBothMultiples = sumOfSecondMultiple +  sumOfFirstMultiple ;
 int squareOfBothMultiples = sumOfBothMultiples * sumOfBothMultiples;
    
    System.out.println(squareOfBothMultiples);
    }
}
