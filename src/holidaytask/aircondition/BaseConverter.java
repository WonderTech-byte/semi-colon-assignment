package holidaytask.aircondition;

import java.util.Arrays;
public class BaseConverter {

    public static void main(String... args) {
        System.out.println(convertToBase("AA",  11, 2));  


    }

    public static String convertToBase(String inputNumber, int sourceBase, int targetBase) {

        String sign = extractSign(inputNumber);
        String unsignedNumber = removeSign(inputNumber);

        String validationResult = validate(unsignedNumber, sourceBase, targetBase);
        if (!validationResult.equals("true")) return validationResult;

        String decimalValue = toDecimal(unsignedNumber, sourceBase);
        String converted = toTargetBase(decimalValue, targetBase);

        return sign + reverseNumber(converted);
    }

  

    public static String extractSign(String number) {
        return number.startsWith("-") ? "-" : "";
    }

    public static String removeSign(String number) {
        return number.startsWith("-") ? number.substring(1) : number;

    }

    

    public static String validate(String number, int sourceBase, int targetBase) {

        if (sourceBase < 2) return sourceBase + " is not a valid base";
        if (targetBase < 2) return targetBase + " is not a valid base";

        for (char digit : number.toUpperCase().toCharArray()) {
            int digitValue = digitToValue(digit);
            if (digitValue >= sourceBase) {
                return number + " is not a base " + sourceBase + " number";
            }
        }
        return "true";
    }

   

    public static String toDecimal(String number, int base) {

        int[] digits = splitToValues(number);
        int sum = 0;
        int power = 0;

        for (int index = digits.length - 1; index >= 0; index--) {
            sum += digits[index] * Math.pow(base, power++);
        }
        return sum + "";
    }

    public static String toTargetBase(String decimal, int targetBase) {
        int number = Integer.parseInt(decimal);
        String result = "";
        if (number < 0) number *= -1;
        while (number != 0) {
            int remainder = number % targetBase;
            number = number / targetBase;

            if (remainder > 9) { result += valueToDigit(remainder);}
             else {result += remainder;}
        }
        return result;
    }

    

    public static int digitToValue(char digit) {
        if (digit >= '0' && digit <= '9') { return digit - '0';}
        return digit - 'A' + 10;
    }


    public static char valueToDigit(int value) {
        return (char) ('A' + value - 10);
    }

   
    public static int[] splitToValues(String number) {
        int[] values = new int[number.length()];
        int position = 0;

        for (char digit : number.toUpperCase().toCharArray()) {
            values[position++] = digitToValue(digit);
        }
        return values;
    }

    public static String reverseNumber(String number) {

        String reversed = "";
        for (int index = number.length() - 1; index >= 0; index--) {
            reversed += number.charAt(index);
        }
        return reversed;
    }
}

