package personalpractice.personalP;

import java.util.ArrayList;
import java.util.List;

class StudentService{

    StudentRepository repository = new StudentRepository();

    public void addStudent(String name, int age){
        repository.save(new StudentModel(name, age));
    }


    public boolean isExist(String name){
        for (StudentModel student: repository.allStudent()){
            if(student.getName().equalsIgnoreCase(name))
                 return true;
        } return false;
    }

    public void removeStudent(int index){
       try{
           repository.removeStudent(index);
       }catch (IndexOutOfBoundsException e){

       }
    }

    public List<StudentModel> allStudent(){
        return repository.allStudent();
    }

    public boolean subjectExist(String name, String subject){
       if(isExist(name)){
           for(StudentModel student: repository.allStudent()){
               List<SubjectScore> subjects = student.getSubjectScore();
               for(SubjectScore studentSubjects: subjects){
                   if(studentSubjects.getSubject().equalsIgnoreCase(subject)) return true;
               } return false;
           }
       } return false;

    }

    public void addSubjectScore(String name, String subject, int score){
            for(StudentModel student: repository.allStudent()){
                if(student.getName().equalsIgnoreCase(name)){
                    student.addSubjectScore(subject, score);
                }
            }
    }

    public String studentInfo(String name){
        for (StudentModel student: repository.allStudent()){
            if(student.getName().equalsIgnoreCase(name)){
                return student.getInfo();
            }
        } return "Student not found";
    }


    public List<String> getAllSubject(String name){
        for(StudentModel student: repository.allStudent()){
            if(student.getName().equalsIgnoreCase(name)){
                return student.getAllSubject();
            }
        }  return null;
    }

    public List<Integer> getAllScore(String name){
        for(StudentModel student: repository.allStudent()){
            if(student.getName().equalsIgnoreCase(name)){
                return student.getAllScore();
            }
        }  return null;
    }

    public List<SubjectScore> subjectScoreInfo(String name){
        for(StudentModel student: repository.allStudent()){
            if(student.getName().equalsIgnoreCase(name)){
               return student.getSubjectScore();
            }
        }
        return null;
    }


    public double getAverageScore(List<Integer> scores){
        double average = 1;
        if(!scores.isEmpty()){
            for(Integer score: scores){
                average += score;
            }return (double) average / scores.size();
        }
        return 0;
    }

    public void changeSubject(String name, String subject, String newSubject){
        if(isExist(name)){
            for(StudentModel student: repository.allStudent()){
                student.setSubject(subject, newSubject);
            }
        }
    }

    public void changeScore(String name, String subject, int score){
        if(isExist(name)){
            for(StudentModel student: repository.allStudent()){
                student.setScore(subject, score);
            }
        }

    }

    public String getGrade(double average){
        if(average >= 20 && average <=45){
            return "F";
        }else if(average >= 45 && average <= 65){
            return "E";
        }else if(average >= 65 && average <= 75){
            return "C";
        }else if(average >= 75 && average <= 85){
            return "B";
        }else if(average >= 85 && average <= 100){
            return "A";
        }
        return "";
    }

}