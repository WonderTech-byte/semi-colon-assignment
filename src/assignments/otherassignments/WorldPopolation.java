package assignments.otherassignments;

import java.util.Scanner;
public class WorldPopolation{
    public static void main(String[]arg){
        Scanner input = new Scanner (System.in);

      System.out.print("Enter Numbers of year from Now to view Population: ");
        int num = input.nextInt();

        int population = 830000000;
        double prediction = population * (num + 0.00087);
        double newPopulation = prediction;        
        
        System.out.printf("%d%n", newPopulation);
    

    }
}
