package personalpractice.personalP;

import java.util.Arrays;

class ArrayFunction{
     public static void main(String...args){

        int[][] numbers =  {{5,6},{0,-1},{6,8},{9,2},{12,5}};
        System.out.println("LargestAndSmallest:  " + Arrays.deepToString(largestAndSmallest(numbers)));
        
    }

    
           
 

   public static int[] largestArrayIndex(int[][] numbers){
        int[] largestIndex = new int[2];
        for(int index = 0; index < numbers.length; index++){
            for(int count = 0; count < numbers[0].length; count++){
              if( numbers[0][0] < numbers[index][count]){
                   largestIndex[0] =index; 
                   largestIndex[1] = count;
               }
            }
        }
        return largestIndex;
    }


     public static int[] SmallestArrayIndex(int[][] numbers){
        int[] smallesttIndex = new int[2];
        for(int index = 0; index < numbers.length; index++){
            for(int count = 1; count < numbers[0].length; count++){
              if(numbers[index][count] < numbers[0][0]){
                   smallesttIndex[0] = index; 
                   smallesttIndex[1] = count;
               }
            }
        }
        return smallesttIndex;
    }


    public static int[][] largestAndSmallest(int[][] numbers){
        int[] largest = largestArrayIndex(numbers);
        int[] smallest = SmallestArrayIndex(numbers);
        int[][] largestAndSmallest = {largest, smallest};
        return largestAndSmallest;
    }



}
