package firedrill.second;

class Pyramid{
    public static void main(String...args){

    pyramid(5);


         
    }


    public static void pyramid(int number){
        for(int count = 1; count<= number; count++){
            for(int index = 1; index <= ((number -2) +1) -count; index++){
                System.out.print("  ");
            }
            for(int secondIndex = 1; secondIndex <= count; secondIndex++){
                System.out.print("* ");
            }

            for(int secondIndex = 1; secondIndex <= count-1; secondIndex++){
                System.out.print("* ");
            }
            System.out.println(" ");
          }


         
         for(int count = 0; count<= (number -2); count++){
            for(int index = 1; index <= count; index++){
                System.out.print("  ");
            }
            for(int secondIndex = 1; secondIndex <= ((number -2) +1) -count; secondIndex++){
                System.out.print("* ");
            }
            for(int secondIndex = 1; secondIndex <= ((number -2)) -count; secondIndex++){
                System.out.print("* ");
            }
            System.out.println(" ");
          }
    }












}
