package personalpractice.personalP;

import java.util.InputMismatchException;
import java.util.Scanner;

class StudentManagementController{
    StudentService service = new StudentService();
    Scanner input = new Scanner(System.in);

    public void start(){
        int option = -1;
        while(option != 0){
            displayMenu();
            try{
                option = input.nextInt();
            }catch(InputMismatchException e){
                System.out.print("Invalid input, Enter only Numbers: ");
                input.nextLine();
                option = input.nextInt();
            }
            input.nextLine();
            switch (option){
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> addStudentScore();
                case 4 -> updateStudentSubject();
                case 5 -> updateStudentScore();
                case 6 -> studentResult();
                case 7 -> viewAllStudent();
                default -> System.out.println("Enter the right option");

            }
        }
    }


    public void displayMenu(){
       String menu = """
               STUDENT MANAGEMNT SYSTEM
               =========================
               1. Add Student;
               2. Remove Student;
               3. Add subject and scor for student;
               4. Update Student Subject;
               5. Update student score
               6. view Student Result;
               7. View All Student;
               0. Exit 
               ============================
               """;
        System.out.print(menu+"\nEnter Option: ");

    }

    public void addStudent(){
        System.out.print("Enter Student Name:");
        String name = input.nextLine().trim().toUpperCase();
        int age = 0;
        if( name.length() <=2){
            System.out.print("Invalid input, Retry again: ");
             name = input.nextLine().trim().toUpperCase();
            if(name.length() <=2)return;
        }

        System.out.print("Enter Student Age: ");
        try{
            age = input.nextInt();
            if(age <= 0 || age > 50){
                System.out.print("Invalid age, Try Again: ");
                age = input.nextInt();
            }
        }catch (InputMismatchException e){
            System.out.print("Invalid Input try Again: ");
            input.nextLine();

            age = input.nextInt();
            if(age <= 0 || age > 50){
                System.out.print("Invalid age, Try Again: ");
               try{
                   age = input.nextInt();
               }catch (InputMismatchException f){}
            }
        }
        service.addStudent(name, age);
        System.out.println("Added Student successfully");
    }

    public void removeStudent(){
        viewAllStudent();
        int index = 0;
        System.out.print("Enter Student S/N: ");
        try{
            index = input.nextInt();
            if(index > service.allStudent().size()) {
                System.out.print("Invalid S/N, Try Again: ");
                index = input.nextInt();
            }else{
                service.removeStudent(index);
            }
        }catch(InputMismatchException e){
            input.nextLine();
            System.out.print("Invalid S/N Try Again: ");
           try{
               index = input.nextInt();
           }catch(InputMismatchException g){
               System.out.println("Invalid input");
           }
            service.removeStudent(index);
        }
    }

    public void addStudentScore(){
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        String subject = "";
        int score = 0;
        if(service.isExist(name)){
            System.out.print("Enter subject: ");
            subject = input.nextLine();
                System.out.print("Enter score: ");
                try{
                    score = input.nextInt();
                }catch (InputMismatchException e){
                    System.out.print("Invalid Input try Again: ");
                    input.nextLine();
                    score = input.nextInt();
                    service.addSubjectScore(name, subject, score);
                }
            System.out.println("subject and score, Added successfully");
        }else{
            System.out.println("Name does not exist");
            return;
        }
    }

    public void updateStudentSubject(){
        String name = "";
        String subject = "";
        String newsubject = "";

        System.out.print("Enter Student Name: ");
        name = input.nextLine();
        if(service.isExist(name)){
            System.out.print("Enter subject: ");
            if(service.subjectExist(name, subject)){
                System.out.print("Enter new Subject: ");
                newsubject = input.nextLine().trim().strip();
                if(!newsubject.matches("[a-z-A-Z-1-9]") || newsubject.length() < 2){
                    System.out.print("Invalid Input, Enter Again: ");
                    newsubject = input.nextLine();
                    if(!newsubject.matches("[a-z-A-Z-1-9]") || newsubject.length() < 2)return;
                    service.changeSubject(name,subject, newsubject);
                }else{
                    System.out.println("Invalid subject Type");
                    return;
                }
            }else {
                System.out.println("Subject not found for student");
                return;
            }
        }else{
            System.out.println("Name not found");
            return;
        }
    }

    public void updateStudentScore(){
        String name = "";
        String subject = "";
        int score = 0;

        System.out.print("Enter Student Name: ");
        name = input.nextLine();
        if(service.isExist(name)){
            System.out.print("Enter subject: ");
            if(service.subjectExist(name, subject)){
                System.out.print("Enter new Subject: ");
                try{
                    score = input.nextInt();
                } catch (InputMismatchException e){
                    System.out.print("Invalid score, Enter again: ");
                    input.nextLine();
                    score = input.nextInt();
                    service.changeScore(name, subject, score);
                }
            }else {
                System.out.println("Subject not found for student");
                return;
            }
        }else{
            System.out.println("Name not found");
            return;
        }
    }


    public void studentResult(){
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        if(service.isExist(name)){
            if(service.subjectScoreInfo(name).isEmpty()){
                System.out.println("Empty student score");
            }else{
                for(SubjectScore subjectScore: service.subjectScoreInfo(name)){
                    System.out.println("Subject: " +subjectScore.getSubject() +" ->" +subjectScore.getScore() );
                }
            }
            double average = service.getAverageScore(service.getAllScore(name));
            System.out.println("Grade: " +average + "\n" + service.getGrade(average));
        }else{
            System.out.println("Name  not found in record!!");
        }

    }

    public void viewAllStudent(){
        if(service.allStudent().isEmpty()){
            System.out.println("No student found in record");
        }else{
            for(StudentModel student: service.allStudent()){
                int count = 1;
                System.out.println((count++)+". "+student.getName());
            }
        }
    }


}