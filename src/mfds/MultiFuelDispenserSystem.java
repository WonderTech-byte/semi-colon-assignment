package mfds;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.time.LocalDate;


public class MultiFuelDispenserSystem{
    static List<String> receipts= new ArrayList<>();

     public static String getFuelType(int fuelType){
        fuelType -= 1;
        String[] fuelTypes =  {"Petrol", "Diesel", "Kerosene", "Gas"};
        return fuelTypes[fuelType];
    }

    public static int getFuelPricePerLiter(int fuelType){
        fuelType -= 1;
        int[] fuelPrices =  {650, 720, 550, 480};
        return fuelPrices[fuelType];
    }


    public static String getFuelLiterByAmount(int amount, int fuelPrice){
       return String.format("%.1f", (double)amount/fuelPrice);
    }

    public static double getAmountByLiter(int fuelType, double liter){
        int fuelPricePerLiter = getFuelPricePerLiter(fuelType);
        return (double) fuelPricePerLiter * liter;
    }
    
    public static String getReciept(String fuelType, double AmountOfFuel, double litersOfFuel){
        String reciept = 
                         "===============================\n"
                       + "= Product:\t" + fuelType + "        \n"
                       + "= Amount :\t" + AmountOfFuel + "    \n"
                       + "= Liters :\t" + litersOfFuel + "    \n"
                       + "Thanks for Your Patronage         \n"
                       + "===============================";
        return reciept;
    }

    public static String getReciept(String fuelType, int AmountOfFuel, String litersOfFuel){
        String reciept = 
                        "===============================\n"
                       + "= Product:\t" + fuelType + "        \n"
                       + "= Amount :\t" + AmountOfFuel + "    \n"
                       + "= Liters :\t" + litersOfFuel + "    \n"
                       + "Thanks for Your Patronage         \n"
                       + "===============================";
        return reciept;
    }
    
    public static String getRecieptForHistory(String fuelType, int AmountOfFuel, String litersOfFuel){
        String reciept = 
                        "===============================\n"
                       + "= Product:\t" + fuelType + "        \n"
                       + "= Amount :\t" + AmountOfFuel + "    \n"
                       + "= Liters :\t" + litersOfFuel + "    \n"
                       + "= Date   :\t" + LocalDate.now() + "\n"
                       + "===============================";
        return reciept;
    }

     public static String getRecieptForHistory(String fuelType, double AmountOfFuel, double litersOfFuel){
        String reciept = 
                        "===============================\n"
                       + "= Product:\t" + fuelType + "        \n"
                       + "= Amount :\t" + AmountOfFuel + "    \n"
                       + "= Liters :\t" + litersOfFuel + "    \n"
                       + "= Date   :\t" + LocalDate.now() + "\n"
                       + "===============================";
        return reciept;
    }


    public static void saveReceipt(String reciept){
        receipts.add(reciept);
    }

    public static void displayReceipt(){
        if(receipts.isEmpty()) System.out.println("No History Yet");
        for(String receipt: receipts){
            System.out.println(receipt);
        }
    }

    public static void savingState(){
        System.out.print("Saving Transaction History");
        for(int index = 0; index < 6; index++){
            try{ Thread.sleep(800); }
            catch(InterruptedException error){}
            System.out.print(".");
        }
        System.out.println("");
    }
    

    public  static int inputExceptionHandler(Scanner input){
        int integerInput = 0;        
        while(true){
            try{
                integerInput = input.nextInt();    
                break;    
            }catch(InputMismatchException error){
                input.nextLine();
                System.out.print("Invalid input Try Again: ");
            }
        } return integerInput;
        
    }

     public  static double inputExceptionHandlerforDouble(Scanner input){
        double doubleInput = 0;        
        while(true){
            try{
                doubleInput = input.nextDouble();    
                break;    
            }catch(InputMismatchException error){
                input.nextLine();
                System.out.print("Invalid input Try Again: ");
            }
        } return doubleInput;
        
    }


}
