package assignments.otherassignments;

import java.util.Arrays;
class FunctionsPepperSnack{
    public static void main(String...args){
    
    int[] numbers = {3,5,6,8,10, 89, 78};
    String[] word = { "samuel", "ayobami", "uuu",};
    String[]  words = {"1", "2", "546", "56", "34", "67", "789",};
    int number = 123345;
     

    System.out.println(combineArray(word, words));

    }

//    public static int logistics(int )


    public static int largestOf(int...numbers){
        int largest =0;
        for(int number: numbers){
            if(largest < number)largest = number;
        }
        return largest;
    }

    public static String reverseOf(int...numbers){
        int[] newArray = new int[numbers.length];
        int count = 0;
        for(int index = numbers.length-1; index >= 0; index--){
         newArray[count] = numbers[index];
        count++;
        }return Arrays.toString(newArray);

    }

    public static boolean isPresent(int target, int...numbers){
        for(int number: numbers){
          if(target == number) return true;
        }return false;
    }

    
    public static String oddIndexOf(int...numbers){
        int size;       
        int count = 0;
        if (numbers.length % 2 == 0) size = numbers.length/2;
        else size = (numbers.length - 1) /2;
        int[] newArray = new int[size];
        for(int index = 1; index < numbers.length; index+=2){
            newArray[count] = numbers[index]; 
            count++;
        } return Arrays.toString(newArray);
    }

    public static String evenIndexOf(int...numbers){
        int size;       
        int count = 0;
        if (numbers.length % 2 == 0) size = numbers.length/2;
        else size = (numbers.length + 1) /2;
        int[] newArray = new int[size];
        for(int index = 0; index < numbers.length; index+=2){
            newArray[count] = numbers[index]; 
            count++;
        } return Arrays.toString(newArray);
    }

    public static int sumOf(int...numbers){
        int sum =0;
        for(int number: numbers){
            sum +=number;}
        return sum;
    }

    public static boolean palindrome(String word){
        String newWord = "";
        char[] characters = word.trim().toLowerCase().toCharArray();
        for(char letters: characters){
             newWord = letters + newWord;
        }
            if(word.equals(newWord))return true;
            return false;
        
    }

    public static String concatArray(String[] secondArray, String...firstArray){
    int count = 0;
    String[] newArray = new String[firstArray.length + secondArray.length];
        for(String element: firstArray){
            newArray[count] = element;
               count++;}
     
        for(String element: secondArray){
            newArray[count] = element;
               count++; }
        return Arrays.toString(newArray);
    }
    
    public static String combineArray(String[] firstArray, String...secondArray){
        int size = firstArray.length + secondArray.length;
        String[] newArray = new String[size];
        int index = 0;
        for(int count = 0; count < size/2; count+=1){
             if(count != firstArray.length) newArray[count* 2] = firstArray[count];
             if(index != secondArray.length) newArray[(count*2) + 1] = secondArray[count]; 
                index = count+1;
               if(newArray[size -1] == null && secondArray.length < firstArray.length)  
                newArray[size-1] = firstArray[firstArray.length-1];      
               if(newArray[size -1] == null && secondArray.length > firstArray.length)  
                newArray[size-1] = secondArray[secondArray.length-1];
                      
        }
        return Arrays.toString(newArray);       
    }

//    public static String toArray(int...numbers){
//        int[]
//    }

    

}
