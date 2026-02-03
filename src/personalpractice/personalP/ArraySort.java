package personalpractice.personalP;

import java.util.Arrays;
class ArraySort{
    public static void main(String...arg) {

        int[] numbers = {3, 6, 4, 7};
        System.out.println(Arrays.toString(sortArray(numbers)));

    }


    public static int[] sortArray(int[] numbers){
        for(int index= 0; index < numbers.length; index++){
            for(int count = 1; count < numbers.length; count++){
                if(numbers[index] < numbers[count]){
                    numbers[count] = numbers[index] ^ numbers[count];
                    numbers[index] = numbers[index] ^ numbers[count];
                    numbers[count] = numbers[index] ^ numbers[count];
                }
            }
        }
        return numbers;
    }


}
