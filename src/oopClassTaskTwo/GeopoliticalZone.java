package oopClassTaskTwo;

import java.util.Scanner;

public class GeopoliticalZone {

    public static void main(String...arg){
        System.out.print("Enter state IN Nigeria to get its Geopolitical Zone: ");
        String state = new Scanner(System.in).nextLine();
        state = (state.substring(0,1).toUpperCase() + state.substring(1)).replace(" ", "_");

        GeoPoliticalZones zone = getGeoState(state);
        if(zone != null) System.out.println("===> State Belongs to " + zone);
    }


    private static GeoPoliticalZones getGeoState(String state) {
        try {
          return GeoPoliticalZones.getGeoPoliticalZoneState(state);
        }catch (IllegalArgumentException exception) {
            System.out.println("Invalid state " + state + " does not exist.\n you can check your spelling and try again");
        }return null;




    }


}
