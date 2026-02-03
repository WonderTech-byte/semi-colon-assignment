package firedrill.second;

import firedrill.ParkingLot;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.lang.IndexOutOfBoundsException;

public class Main {

    public static void displayParkingSpace(List<Integer> parkingSpace) {
        System.out.println("==================================");
        System.out.println(" LOT NUMBER\tAVAILABILITY");
        System.out.println("==================================");
        for (int number = 1; number <= 20; number++) {
            int index = number - 1;
            if (parkingSpace.get(index) == 0) {
                System.out.println("\t" + number + "  \tavailable");
            } else {
                System.out.println("\t" + number + "  \t[occupied]");
            }
        }
    }

    
    public static void main(String[] args) {

        List<Integer> parkingSpace = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            parkingSpace.add(0);
        }

        ParkingLot parkingLot = new ParkingLot();

        String menu = """
             
                CAR PARK SYSTEM
            =======================
            1. Check availability
            2. park car
            3. unpark car
            0.  opt out
            ======================
            """;

        int option = -1;
        Scanner scanner = new Scanner(System.in);

        while (option != 0) {
            System.out.println(menu);
            
            boolean isTrue = true;
            while(isTrue){
                try{
                    option = scanner.nextInt();
                    isTrue = false;
                }catch(InputMismatchException invalidInput){
                    scanner.nextLine();
                    System.out.print("Invalid input, try again: ");
                }
            }

            switch (option) {
                case 0 -> option = 0;
                case 1 -> displayParkingSpace(parkingSpace);

                case 2 -> {
                    System.out.println(
                        "Choose from the available parking space\n" +
                        parkingLot.unoccupiedSpace(parkingSpace)
                    );
                    int parkSpace = scanner.nextInt();
                    for(Integer space: parkingLot.unoccupiedSpace(parkingSpace)){
                        if(parkSpace != space){
                            System.out.print("Enter valid space number: ");
                            boolean isValid = true;
                             while(isValid){
                                try{
                                   parkSpace = scanner.nextInt();
                                    isValid = false;
                                }catch(InputMismatchException invalidInput){
                                    scanner.nextLine();
                                    System.out.print("Invalid input, try again: ");
                                }catch(IndexOutOfBoundsException arrayOutOfBond){
                                    scanner.nextLine();
                                    System.out.print("Enter valid input: ");
                                }
                            }
                        }
                        String parking = parkingLot.bookSlot(parkingSpace, parkSpace - 1);
                        System.out.println(parking);
                        break;
                    }
                
                    
                }

                case 3 -> {
                    System.out.println(
                        "Enter occupied space Number\n" +
                        parkingLot.occupiedSpace(parkingSpace)
                    );
                    int parkSpace = scanner.nextInt();
                    int index = 0;
                    for(Integer space:parkingLot.occupiedSpace(parkingSpace)){
                        if(parkSpace != space){ 
                             System.out.print("Enter valid space number: ");
                             boolean isValid = true;
                             while(isValid){
                                try{
                                   parkSpace = scanner.nextInt();
                                    isValid = false;
                                }catch(InputMismatchException invalidInput){
                                    scanner.nextLine();
                                    System.out.print("Invalid input, try again: ");
                                }catch(IndexOutOfBoundsException arrayOutOfBond){
                                    scanner.nextLine();
                                    System.out.print("Enter valid input: ");
                                }
                            }
                        }
                         String parking = parkingLot.unoccupySlot(parkingSpace, parkSpace - 1);
                         System.out.println(parking);
                         break;
                    }
                    
                }
            }
        }
    }
}

