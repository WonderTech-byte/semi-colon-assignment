package others;

class LoadingSequence{
    public static void main(String...agr)throws InterruptedException{

        for(int load = 0; load < 4; load++ ){
            Thread.sleep(1000);
            if(load ==0)System.out.print("Saving");
            System.out.print(".");
        }   

        System.out.println();

        for(int load = 0; load < 11; load++ ){
            Thread.sleep(1000);
            System.out.print(">");
        }
        System.out.println("\nsaved successfully");        
    }
    
}


