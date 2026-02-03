package phasegate.day;

public class TaskSix{
    public static void main(String...args){
        
        int[] numbers = {2,3,4,5,6,7,7};

        int largest = numbers[0];
        for(int element: numbers){
            if(largest < element) largest = element;
        }
        System.out.println(largest);
    }


}
