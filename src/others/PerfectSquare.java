package others;

import java.util.Arrays;

public class PerfectSquare{
    public static void main(String...arg){
        int[] numbers =  {1,4,6,16,18,47};
        System.out.println(Arrays.toString(checkPerfectSquare(numbers)));
    }


    public static boolean[] checkPerfectSquare(int[] array){
       int length = array.length;
    
        boolean[] isPerfect = new boolean[length];
        int count = 0;

        while(count != (length-1)){
         int target = array[count++];
         
          for(int index = 0; index < (target/2); index++){
           int counter = 0;
                if((index * index) == target){
                    isPerfect[counter++] = true;
                }
            }
      }        
        
         return isPerfect;
    }

    

}
