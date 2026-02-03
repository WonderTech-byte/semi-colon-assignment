package mfds;

import java.util.Scanner;
public class Main{
    public static void main(String...arg){
    Scanner input = new Scanner(System.in);

    MultiFuelDispenserSystem fuelDispenser = new MultiFuelDispenserSystem();

    String pretroleumType = """ 
        ========================
        1. Petrol   => 650/liter
        2. Disel    => 720/liter
        3. Kerosene => 550/liter
        4. Gas      => 480/liter
        ========================
    """;

    String menu = """ 
        ===========================
        1. Buy Petroleum
        2. Show Petroleum History
        0. Exit
        ===========================
    """;

    int option = -1;
    while(option != 0){

        System.out.print(menu + "\tEnter input: ");
        option = fuelDispenser.inputExceptionHandler(input);
         while(true){
                if(option >  2 || option < 1 && option != 0){
                    System.out.print("Choose between (0-2): ");
                    option = fuelDispenser.inputExceptionHandler(input);
                }else{break;}
            }

            if(option == 1){
                System.out.print(pretroleumType + "\nChoose Petroleum type: ");
                int fuelType = fuelDispenser.inputExceptionHandler(input);

                while(true){
                    if(fuelType >  4 || fuelType < 1){
                        System.out.print("Choose between (1-4): ");
                        fuelType = fuelDispenser.inputExceptionHandler(input);
                    }else{break;}
                }

                input.nextLine();
                System.out.print("Liter or Amount: ");
                String choice = input.nextLine().toLowerCase().trim();
                while(true){
                    if(!choice.equals("liter") && !choice.equals("amount")){
                        System.out.print("Enter valid input(liter or amount): ");
                        choice = input.nextLine().toLowerCase().trim();
                    }else{break;}
                }                

                switch(choice){
                    case "liter" ->{
                        String fuelName = fuelDispenser.getFuelType(fuelType);
                        int pricePerLiter = fuelDispenser.getFuelPricePerLiter(fuelType);
                        System.out.print("\nHow Many liters of " + fuelName.toUpperCase() +" are you buying " + "(" +pricePerLiter + "/L) " + ":" );
                         double fuelLiters = fuelDispenser.inputExceptionHandlerforDouble(input);

                            input.nextLine();
                            while(true){
                                if(fuelLiters !=1 && fuelLiters > 50){
                                    System.out.print("Liters must be between 1-50: ");
                                    fuelLiters = fuelDispenser.inputExceptionHandler(input);
                                }else{break;}
                            }
                            fuelName = fuelDispenser.getFuelType(fuelType);
                            double amount = fuelDispenser.getAmountByLiter(fuelType,fuelLiters);
                            String receipt = fuelDispenser.getReciept(fuelName, amount, fuelLiters);
                            String receiptForHistory = fuelDispenser.getRecieptForHistory(fuelName,amount,fuelLiters);
                    
                            System.out.println("\nCustomers Transaction Receipt" );
                            System.out.println(receipt);
                            fuelDispenser.savingState();
                            fuelDispenser.saveReceipt(receiptForHistory);
                            
                     }
                    case "amount" ->{

                        String fuelName = fuelDispenser.getFuelType(fuelType);
                        int pricePerLiter = fuelDispenser.getFuelPricePerLiter(fuelType);
                         System.out.print("How Much " + fuelName.toUpperCase() +" are you buying " + "(" +pricePerLiter + "/L) " + ":" );
                        int amount = fuelDispenser.inputExceptionHandler(input);

                        if(amount > (pricePerLiter * 50)){
                            System.out.print("Amount cannot be greater than equivalent of " + fuelName+ " in 50Liters\nEnter lesser value: ");
                            amount = fuelDispenser.inputExceptionHandler(input);
                        }
                        int fuelPrice = fuelDispenser.getFuelPricePerLiter(fuelType);
                        
                        input.nextLine();
                        if(amount < fuelPrice ){
                            System.out.print("Amount must be above a liter price!!!");
                            System.out.print("\nHow Much " + fuelName.toUpperCase() +" are you buying " + "(" +pricePerLiter + "/L) " + ":" );
                            amount = fuelDispenser.inputExceptionHandler(input);
                        }

                            fuelPrice = fuelDispenser.getFuelPricePerLiter(fuelType);
                            String liter = fuelDispenser.getFuelLiterByAmount(amount, fuelPrice);
                            fuelName = fuelDispenser.getFuelType(fuelType);
                            String receipt = fuelDispenser.getReciept(fuelName,amount, liter);
                            String receiptForHistory = fuelDispenser.getRecieptForHistory(fuelName,amount,liter);

                            System.out.println("\nCustomers Transaction Receipt" );
                            System.out.println(receipt);
                            fuelDispenser.savingState();
                            fuelDispenser.saveReceipt(receiptForHistory);
                  }
            }

            }else if(option == 2){ fuelDispenser.displayReceipt();} 
    }
    

 
    


    

    }

}
