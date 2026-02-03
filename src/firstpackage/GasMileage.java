package firstpackage;

import  java.util.Scanner;
public class GasMileage {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
    boolean isTrue = true;
    double gasMileage =0;
    double milePerGallon= 0;
    int gallon = 0;
    int counter = 0;
    double sum = 0;

    while(isTrue){
     System.out.print("Enter Miles Driver or enter 0 to Exit: ");
     int mileCovered = input.nextInt();

        if (mileCovered == 0){
            isTrue = false;
            break;
          
        }

     System.out.print("Enter Gallon used:  ");
     gallon = input.nextInt();

        milePerGallon = mileCovered / gallon;
        sum = sum + milePerGallon;

    System.out.println("================================");
    System.out.println(milePerGallon + " used in " + mileCovered );
    System.out.println("================================");


      counter++;
    
    }
    double average = sum/counter ;
    System.out.println(" the total average of gasmileage used is: "+  average);
   




    
    
    }
}
