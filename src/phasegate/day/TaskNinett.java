package phasegate.day;

public class TaskNinett{
    public static void main(String...args){
        
        int[] numbers = {2,3,4,5,6,7,7};

        int maximum = numbers[0];
        int minimum = numbers[0];
        for(int index : numbers){
           if(index > maximum) maximum = index;
                       
         
           if(index < minimum) minimum = index;
        } System.out.println("Minimum: " + minimum);
           System.out.println("Maximum: " + maximum);
       
    }


}
