package others;

class Dog{
    
    private String name;
    private int age;

     Dog(){
        this("Bingo", 21);

    }


    Dog(String name, int age){
        this.name = name;
        this.age = age;
    }    

   
    public void bark(){
        System.out.println(this.name + " Barks");
    }

}


