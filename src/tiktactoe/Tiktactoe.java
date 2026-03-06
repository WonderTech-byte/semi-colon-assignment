package tiktactoe;

import java.util.Arrays;

import static java.lang.IO.println;
import static java.util.Arrays.stream;

public class Tiktactoe {
    static void main(String[] args) {



        printArray( tictactoe());
        printArray( tictactoeArray());

    }

    public static  char[][] tictactoeArray(){

        char[][] tictactoArray = {{'X', 'X', 'X'},
                                  {'0', 'X', '0'},
                                  {'X', '0', 'X'}
        };

        return tictactoArray;
    }


    public static char[][] tictactoe() {
        char[][] initialArray = tictactoeArray();
        char[][] newArray = new char[initialArray.length][initialArray[0].length];

        for(int index = 0; index < initialArray.length; index++){
            for( int count = 0; count < initialArray[index].length; count++){
                newArray[index][count] = initialArray[index][count] == 'X' ? '1' : '0' ;
            }
        }
        return  newArray;
    }

    public static  char returnArray(char character){
        if (character == 'X') character = '1';
        return character;
    }

    public  static void printArray(char[][] array){
        for (char[] chars : array) {
            for (char aChar : chars) {
                System.out.print(aChar + " | ");
            }
            println();
        }
        println();
    }


}
