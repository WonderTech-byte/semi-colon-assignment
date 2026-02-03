package phasegate.day;

import java.util.Scanner;
public class TaskTwenty{
    public static void main(String...args){
        
    Scanner input = new Scanner(System.in);

    System.out.print("Enter Word: ");
    String sentence = input.nextLine().toLowerCase();
    String[] sentenceInWord = sentence.split(" ");

    for(String word: sentenceInWord){

        System.out.print(word.substring(0, 1).toUpperCase() + word.substring(1) + " ");
    }System.out.println(" ");
       
    

  

    }

}
