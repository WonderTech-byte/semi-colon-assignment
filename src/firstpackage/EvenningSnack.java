package firstpackage;

import java.util.Arrays;
public class EvenningSnack{
    public static void main(String...args){

     int[] numbers = {2,5,3,8,7,-3};
 

//    System.out.printf("%.2f\n",standardDeviation(numbers));
    System.out.println(Arrays.toString(highestAndLowest(numbers)));


    }

     public static int[] highestAndLowest(int[] numbers){
        int[] newArr = new int[2];
        int largest = numbers[0];
        int count = 0;
        int larg = 0;
        int  small = 0;
        int smallest = numbers[0];
        for(int elements : numbers){
            if(largest < elements) largest = elements;
               if(largest == numbers[count])
                    larg = count;
            if(smallest > elements) smallest = elements;
                 if(smallest == numbers[count])
                    small = count;
                smallest = count;
            count++;
        } 
            newArr[0] = larg;
            newArr[1] = small;        
        return newArr;
    }

   public static int sumOfHighandLOws(int[] numbers){
        int sum = 0;       
         for(int elements: highestAndLowest(numbers)) 
            sum+= elements;

        return sum;
    }


    public static int[] sumOfElement(int target,int[] numbers){
        int[]  sum = new int[2];
        for(int count = 0; count < numbers.length; count++){
            for(int index = 0; index < numbers.length; index++){
                if(target == numbers[count] + numbers[index]){
                     sum[0] = count; 
                     sum[1] = index;
                break;
                }
                   
                
            }
        } return sum;
        
            
    }
}
