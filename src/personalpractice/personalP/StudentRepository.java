package personalpractice.personalP;

import java.util.ArrayList;
import java.util.List;

class StudentRepository{
    List<StudentModel> students = new ArrayList<>();

    public void save(StudentModel student){
        students.add(student);
    }

    public void removeStudent(int index){
        StudentModel student = students.get(index-1);
        students.remove(student);
    }


    public List<StudentModel> allStudent(){
        return students;
    }





}