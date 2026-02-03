package missopetasks;

import java.util.Arrays;

import static holidaytask.aircondition.BaseConverter.toDecimal;

public class BaseConverter{
    
    public static void main(String...arg){
//        System.out.println(toDecimal("1010"));
//        System.out.println(raiseToPower(2,8));
    }

    


     public static String toBase(int number, int newBase){
        String decimal = "";
        if(number < 0) number = number * -1;
        if(number == 0) return decimal + 0;
        while(number != 0){
            int base = number % newBase;          
            number = number/newBase;
            decimal += base;
        }
       return decimal;
    }





    public static int[] toArray(String binary, int newBase){
        int[] decimal = new int[binary.length()];
        int index = 0;
        int conveterd = 0;
        int sum = 0;
        for(char digit: binary.toCharArray()){
            if((digit - '0') >= newBase)return null;
            if((digit - '0') < 0) return null; 
            decimal[index++] = digit - '0';
        }return decimal;

    }

    public static int raiseToPower(int base, int power){
          int products= 1;
        for(int count = 1; count <= power; count++){
            products *= base;
        } return products;
    }


    public static String toDecimal(String number) {
        return "";
    }
}
