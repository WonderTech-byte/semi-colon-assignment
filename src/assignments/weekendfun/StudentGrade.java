package assignments.weekendfun;

import java.util.Scanner;
import java.util.HashMap;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        HashMap<String, Character> Students = new HashMap<>();

        int count = 1;
        boolean isRunning = true;
        String name = " ";
        char grade = ' ';        
        String menu = """
        ========= STUDENT GRADE ========   
        1. Add Student 
        2. Show all student;
        3. Check Student Grade
        4. Update Grade
        """;
        while (isRunning){
            System.out.print(menu + "\n" + "Enter Option: ");
            int option = input.nextInt();

            switch (option){
                case 1 -> {
                    while(count <= 5){
                        System.out.print("Enter Student Name and Grade: ");
                        name = input.next().toUpperCase();    
                        grade = input.next().charAt(0);
                        
                        Students.put(name, grade);
                        input.nextLine();

                        count++;
                    }
                }

                case 2 -> {
                    for(String names : Students.keySet()){
                        int scores = Students.get(names);
                    System.out.println(names + " " + scores);
                    }
                

                }

            }
            
            
            count++;

         }System.out.println(Students);


        
    }
}
