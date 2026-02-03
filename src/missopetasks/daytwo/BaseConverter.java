package missopetasks.daytwo;

import java.util.Arrays;
public class BaseConverter{
    
    public static void main(String...arg){
        System.out.println(toDecimal("0.11"));
    }

    public static String toBinary(int number){
        String decimal = "";
        if(number < 0) number = number * -1;
        if(number == 0) return decimal + 0;
        while(number != 0){
            int base = number % 2;          
            number = number/2;
            decimal += base;
        }
       return decimal;
    }

    public static String binaryOf(int number){
        String decimal = toBinary(number);
        String binary = "";
        for(int index = decimal.length()-1; index >= 0; index--){
            binary += decimal.charAt(index);
        }return binary;
    }


    public static int[] toArray(String binary){
        int[] decimal = new int[binary.length()];
        int index = 0;
        int conveterd = 0;
        int sum = 0;
        for(char digit: binary.toCharArray()){
            if((digit - '0') >= 2)return null;
            if((digit - '0') < 0) return null; 
            decimal[index++] = digit - '0';
        }return decimal;

    }

    public static String toDecimal(String binary){
        int[] decimal = toArray(binary);
        int sum = 0;
        int power = 0;
        if(decimal == null) return "invalid binary input";
        for(int index = decimal.length-1; index >= 0; index--){
            if(decimal[index]== 0) sum += 0;
            sum += decimal[index] * (Math.pow(2,power++));
        }
        return sum+"";
    }

    

}
