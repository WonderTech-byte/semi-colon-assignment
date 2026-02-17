package eob;

import java.util.ArrayList;
import java.util.List;

import static java.lang.IO.print;

public class FunctionTask {

    static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(8);


        print(list);
    }



    public static int smallest(int[] numbers){
        int smallestNumber = numbers[0];
        for(int index =0; index < numbers.length;index++){
            if(numbers[index] < smallestNumber){
                smallestNumber = numbers[index];
            }
        }return smallestNumber;
    }

    public static  int HCF(int[] numbers){
        int smallestNumber = smallest(numbers);
        int hcf = 0;
        int count = 1;

        for(int index = 0; index <= numbers.length; index++){
            while (count != smallestNumber){
                if(numbers[index] % count == 0 && count <= smallestNumber){
                    hcf =  count;
                }
                count++;
            }
        }
        return hcf;
    }

}
