package assignments.otherassignments;

import java.util.Arrays;
public class combineArray{
    public static void main(String[]args){
    
        int[] number = {1,2, 3, 5, 6, 7, };
        int[]  numbers = {33, 23, 54, 56, 34,67};

     

    System.out.println(combineArray(number,numbers));
    }



     public static int isPresent(int target, int...numbers){
        int count = -1;
        for(int number: numbers){
            count++;
          if(target == number) return count;
        
        }return -1;
    }

    public static String combineArray(int[] first, int[] second){
        int size = first.length + second.length;
        
        int firstIndex = 0;
        int secondIndex = 0;
        int[] newArray =  new int[size];

        for(int count = 0; count < size; count++){
            if(count % 2 == 0 && firstIndex < first.length)
                newArray[count] = first[firstIndex++];
            else if(count % 2 == 1 && secondIndex < second.length)
                newArray[count] = second[secondIndex++];
            else if(firstIndex < first.length)
                newArray[count] =  first[firstIndex++];
            else if(secondIndex < second.length)
                newArray[count] = second[secondIndex++];
        }
        return Arrays.toString(newArray);

    }
    
    



}
