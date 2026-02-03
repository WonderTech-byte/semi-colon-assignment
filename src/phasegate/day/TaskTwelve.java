package phasegate.day;


public class TaskTwelve{
    public static void main(String...args){
        
        int[] numbers = {2,4,11,6,56,7,9};
        int largest = 0;
        int secondLargest = 0;
        int index =0;
        
        for(index = 0; index < numbers.length; index++){
            if(largest < numbers[index]){
                largest = numbers[index];
            }           
        } for(int count = 0; count < numbers.length; count++){
                if(numbers[count] < largest){
                 if(secondLargest < numbers[count])secondLargest = numbers[count];
            }
              
            }
            System.out.println(secondLargest);
      
       
    }


}
