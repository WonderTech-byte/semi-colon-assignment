package assignments.sundaytask;

public class CastFloatingPoint {
    public static void main(String[] args) {
     System.out.println("a    b   pow");
    for(int counter = 1; counter < 6; counter++){
        System.out.println(counter + "    " + (counter + 1)+ "   "+ (int)Math.pow(counter, (counter + 1)));
    }
    
    }
}
