package firedrill.second;

public class PerfectNumber{
    public static void main(String...args){


    boolean perfectNumber = isPerfectNumber(543);

    System.out.println(perfectNumber);

    }



    public static boolean isPerfectNumber(int number){

        if(number < 1)return false;

        int factor = 0;
        for(int count = 1; count <= number/2; count++){
            if(number % count == 0){
                factor += count;
            }

        }if(factor == number) return true;
        return false;

    }


}
