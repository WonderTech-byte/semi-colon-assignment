package phasegate.day;

import java.util.Scanner;
public class TaskFifteenTwo{
    public static void main(String...args){
        
    Scanner input = new Scanner(System.in);

    System.out.print("Enter Word ");
    char[] vowels = {'a', 'e', 'i', 'o', 'u'};
    String words = input.nextLine().toLowerCase();
    int counter = 0;

       
    for(char vowel : vowels){
        for(char word : words.toCharArray()){
            if(vowel == word) counter++;        
        }
    }
    System.out.println("Number of vowel: " + counter );
     
    
        
       
       
    }


}
