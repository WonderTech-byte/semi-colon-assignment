package firstpackage;

import java.util.Arrays;
public class StandardDeviation{
    public static void main(String...args){

    int[] numbers = {2,5,3,8,7,-3};
 

//    System.out.printf("%.2f\n",standardDeviation(numbers));



    }
    
       
    public static int[] manipulateArray(int[]  numbers){
      int[] newArr = new int[numbers.length];
        int count = 0;
        for(int elements: numbers){
            if(elements % 2 == 0)newArr[count] = elements * elements;
            if(elements % 2 == 1)newArr[count] = elements + 1;
           if(elements < 0)newArr[count] = elements + 1;
            count++;
        } return newArr;
    

    }



    public static double sumOf(int...numbers){
        double sum = 0;
        for(double elements: numbers){sum += elements;}
        return sum;
    }

    public static int lengthOf(int...numbers){
       int length = 0;
        for(int elements: numbers){length++;}
        return length;
    }
    
    public static double meanOf(int[] numbers){
        double mean = (double)sumOf(numbers)/ lengthOf(numbers);
        return mean;
    }

    public static double[] deviationOf(int[] numbers){
        int count = 0;
        double[] deviationArr = new double[numbers.length];
        for(int elements: numbers){
           double deviation = elements - meanOf(numbers);
            deviationArr[count] = deviation;
            deviation = 0;
            count++;
        }
          return deviationArr;
    }

    public static double[] deviationSquare(int[] numbers){
        int count = 0;
        double[] square = new double[numbers.length];
        for(double elements: deviationOf(numbers)){
           square[count] = elements * elements;
            count++;
        }
        return square;

    }

    public static double varianceOf(int[] numbers){
        double sum= 0;
        for(double elements: deviationSquare(numbers)){
            sum+=elements;
        }return sum/ lengthOf(numbers);
    
    }

    public static double standardDeviation(int[] numbers){
       double standardDeviation = Math.sqrt(varianceOf(numbers));
        return standardDeviation;
    }

    
}
