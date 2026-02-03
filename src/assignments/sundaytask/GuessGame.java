package assignments.sundaytask;

import java.util.Scanner;
import java.util.Random;
public class GuessGame {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        Random random = new Random();


    System.out.print("Guess a number: ");
    int userGuess = input.nextInt();
    int guessNumber = random.nextInt(0, 3);

        while(userGuess != guessNumber){
            

         
            if(userGuess > guessNumber){ 
                System.out.println("Guess too high, Try Again");
             }
            else if(userGuess > guessNumber){
                System.out.println("Guess too low, Try Again");
            }
            else if(userGuess == guessNumber){

                System.out.println("You guess Right");
            }
    
            System.out.print("Guess Again: ");
                userGuess = input.nextInt();
        }


    }
}
