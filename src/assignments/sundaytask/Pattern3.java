package assignments.sundaytask;

public class Pattern3 {
    public static void main(String[] args) {

        for(int counter = 1; counter <= 6; counter++){
                 System.out.println(" ");

            for(int counter2 = 6; counter2 > counter; counter2--){
             System.out.printf("   ");   
 
              }
             
             for(int counter3 = counter; counter3 > 0; counter3--){
            System.out.print(counter3 + "  ");
          
             }

            
        System.out.println(" ");


        }

    }
}
