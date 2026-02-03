package firstpackage;

public class Addition {
    public static void main(String[] args) {
   int addition = 0;     
    for(int counter = 1; counter <= 10; counter++){
        addition += counter;
    }
    System.out.println("The sum of 1 to 10 is : " + addition);
    }
}
