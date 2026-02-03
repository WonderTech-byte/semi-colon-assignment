package phasegate.day;

import java.util.Arrays;
public class TaskFIfteenNew{
    public static void main(String...args){
        
        int[] numbers = {2,6,2,7,3,8};
        int[] newArr = new int[numbers.length];

        int firstPosition = 0;
        int secondPosition = 0;
        boolean isSwapped = true;         
        int index = 0;

        while (isSwapped){
             isSwapped = false;

            for(int count = 1; count < numbers.length -1; count++){
              if(numbers[count] > numbers[count + 1]){
                    isSwapped = true;
                 firstPosition = numbers[count];
                 numbers[count] = numbers[count + 1];
                 numbers[count + 1] = firstPosition;
                 secondPosition = numbers[count + 1];
              }
                 
           }   
      }   
     
       for(int number : numbers){
            newArr[index] = number;
            index++;
        }
             
            
      
           System.out.println(Arrays.toString(newArr));
       
    }


}
