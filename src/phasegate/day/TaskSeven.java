package phasegate.day;

public class TaskSeven{
    public static void main(String...args){
        
        int[] numbers = {2,3,4,5,6,7,7};

        int smallest = numbers[0];
        for(int element: numbers){
            if(smallest > element) smallest = element;
        }
        System.out.println(smallest);
    }


}
