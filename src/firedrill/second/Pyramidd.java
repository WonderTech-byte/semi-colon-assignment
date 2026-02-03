package firedrill.second;

public class Pyramidd{
    public static void main(String...args){

    pyramid();
//    for(int secondIndex = 1; secondIndex <= count; secondIndex++){
//               
//            }
//            System.out.println(" ");
//
//         
//    }
}

public static void pyramid(){
    int number = 5;
        for(int count = 1; count <= number; count +=2){
            for(int index = 1; index <=(number)-count ; index+=2){
                 System.out.print(" ");
            }
            for(int index = 1; index <= count-1 ; index+=2){
                 System.out.print("*");
            }
            for(int indexcount = 0; indexcount <= count ; indexcount+=2){
                 System.out.print("*");
            }System.out.println(" ");
        }
         for(int count = 1; count <= number; count +=2){
            for(int index = 1; index <=count ; index+=2){
                 System.out.print(" ");
            }
            for(int index = 3; index < (number+2)-count ; index+=1){
                 System.out.print("*");
            }System.out.println(" ");
        }
            
            
         


         
     

}







}
