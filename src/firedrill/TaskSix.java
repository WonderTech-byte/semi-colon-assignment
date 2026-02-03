package firedrill;

public class TaskSix{
    public static void main(String...args){
        
 int firstFactor = 1;
 int secondFactor = 1;  
 int number = 0;
 int multiple = 1;
    for(int counter = 1; counter <=5; counter++){
        for(number = 1; number <= 10; number++){          
            if(number % 4 == 0 && number == 4){
              multiple =number; 
            }
        
        }  
         firstFactor *= multiple; 
            System.out.print(firstFactor +" ");
        
     } 
    

        for(int counter = 1; counter <=5; counter++){
            for(number = 1; number <= 10; number++){          
                if(number % 4 == 0 && number !=4){
                    multiple = number;
                   secondFactor *= multiple;
                  }
                
                }
                 
                System.out.print(secondFactor + " ");
        }

    
    System.out.println(" ");
    }
}
