public static void pyramid(int number){
    
        for(int count = 1; count<= (number-3); count++){
            for(int index = 1; index <= ((number-3) +1) -count; index++){
                System.out.print("  ");
            }
            for(int secondIndex = 1; secondIndex <= count; secondIndex++){
                System.out.print("* ");
            }
            System.out.println(" ");
          }


         
         for(int count = 0; count<= (number-3); count++){
            for(int index = 1; index <= count; index++){
                System.out.print("  ");
            }
            for(int secondIndex = 1; secondIndex <= ((number-3) +1) -count; secondIndex++){
                System.out.print("* ");
            }
            System.out.println(" ");
          }
    }

void main() {
}


