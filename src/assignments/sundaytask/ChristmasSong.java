package assignments.sundaytask;

import java.util.Scanner;
public class ChristmasSong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);     
           
    boolean isTrue = true;

    String order = """ 
 1. Fist day
 2. Second day
 3. Third day
 4. Fourth day
 5. Fifth day
 6. Sixth day
 7. Seventh day
 8. Eight day
 9. Nineth day
10. Tenth day
11. Eleventh
     """;

    String SongOrder = """

    1. First Day Of CHRISTMAS
    2. Second Day Of CHRISTMAS
    3. Third Day Of CHRISTMAS
    4. Fourth Day Of CHRISTMAS
    6. Fifth Day Of CHRISTMAS
    7. Sixth Day Of CHRISTMAS
    8. Seventh Day Of CHRISTMAS
    9. Eight Day Of CHRISTMAS
    10. Nineth Day Of CHRISTMAS
    11. Ten Day Of CHRISTMAS
    12. Eleven Day Of CHRISTMAS

     """;

    String verse1 = """ 
         --On the first day of Christmas, my true love sent to me
         --A partridge in a pear tree;
    """;

    String verse2 = """ 
    
        --On the second day of Christmas, my true love sent to me
        --Two turtle doves and
        --A partridge in a pear tree
    """;
    
    String verse3 = """ 
      
        --On the third day of Christmas, my true love sent to me
        --Three french hens
        --Two turtle doves and
        --A partridge in a pear tree
    """;
    
    String verse4 = """ 
      
        --On the fourth day of Christmas, my true love sent to me
        --Four calling birds
        --Three french hens
        --Two turtle doves and
        --A partridge in a pear tree
    """;

    String verse5 = """ 

        --On the fifth day of Christmas, my true love sent to me
        --Five golden rings
        --Four calling birds
        --Three french hens
        --Two turtle doves and
        --A partridge in a pear tree
    """;

    String verse6 = """ 
        
        --On the sixth day of Christmas, my true love sent to me
        --Six geese a-laying
        --Five golden rings
        --Four calling birds
        --Three french hens
        --Two turtle doves and
        --A partridge in a pear tree
    """;

    String verse7 = """
            
        --On the seventh day of Christmas, my true love sent to me
        --Seven swans a-swimming
        --Six geese a-laying
        --Five golden rings
        --Four calling birds
        --Three french hens
        --Two turtle doves and
        --A partridge in a pear tree
     """;

        while(isTrue){

    System.out.print("Enter number to display verse: ");
    int verse = input.nextInt();



        }
    

        while (isTrue){


    System.out.print("Enter number to display verse: ");
    int verse = input.nextInt();

       switch(verse){
            case 1 -> System.out.println(verse1);
            case 2 -> System.out.println(verse2);
            case 3 -> System.out.println(verse3);
            case 4 -> System.out.println(verse4);
            case 5 -> System.out.println(verse5);
            case 6 -> System.out.println(verse6);
            case 7 -> System.out.println(verse7);
            case 8 -> isTrue = false;


        }


        }
    }
}
