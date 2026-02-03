package missopetasks;

class WordReformation{

    public static void main(String...arg){
    
   
//        System.out.println(letterCheckAndReverse("dayo", 'a'));
    }




    public static String letterCheckAndReverse(String word, char letter){
        int indexOfLetter = word.indexOf(letter);
        int count = word.length();
        String reverse = word.substring(0, indexOfLetter+1);
        
        for(int index = word.length() - 1; index != indexOfLetter; index--){
            if(count == indexOfLetter)break;
             reverse +=word.charAt(index);
        }
        
        return reverse ;
    }







}
