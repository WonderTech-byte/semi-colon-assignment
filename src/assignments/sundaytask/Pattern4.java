package assignments.sundaytask;

public class Pattern4 {
    public static void main(String[] args) {

        for(int counter = 1; counter <= 6; counter++){
          System.out.println("  ");

        for(int counter2 = 1; counter2 < counter; counter2++){
            System.out.printf("   ");
          
        }
        for(int counter3 = 1; counter3 < 8- counter; counter3++){
            System.out.printf(counter3 + "  ");
          
        }
          System.out.println("  ");

    }

       


        

    
   }
    
}
