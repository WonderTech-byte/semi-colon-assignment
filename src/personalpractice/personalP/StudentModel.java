package personalpractice.personalP;

import java.util.ArrayList;
import java.util.List;

class StudentModel{
    private String name;
    private int age;
    private List<SubjectScore> studentScores;

    public StudentModel(String name, int age) {
        this.name = name;
        this.age = age;
        this.studentScores = new ArrayList<>();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void addSubjectScore(String subject, int score){
        studentScores.add( new SubjectScore(subject, score));
    }


    public List<SubjectScore> getSubjectScore(){
        return studentScores;
    }

    public List<String> getAllSubject(){
        List<String> subjects = new ArrayList<>();
        for(SubjectScore subjectScore: getSubjectScore()){
            subjects.add(subjectScore.getSubject());
        } return subjects;
    }

    public List<Integer> getAllScore(){
        List<Integer> scores = new ArrayList<>();
        for(SubjectScore score: getSubjectScore()){
            scores.add(score.getScore());
        } return scores;
    }

    public String getSubject(){
        String studentSubject = "";
        for(SubjectScore subject: getSubjectScore()){
            return studentSubject = subject.getSubject();
        } return studentSubject;
    }

    public void setSubject(String subject, String newSubject){
        for(SubjectScore studentSubject: getSubjectScore()){
            if(studentSubject.getSubject().equalsIgnoreCase(subject)){
                studentSubject.setSubject(newSubject);
            }
        }
    }

    public void setScore(String subject, int score){
        for(int index = 0; index < studentScores.size(); index++){
            if(studentScores.get(index).getSubject().equalsIgnoreCase(subject)){
                studentScores.set(index, new SubjectScore(subject, score));
            }
        }
    }

    public String getInfo(){
        return "Name: " + this.name +"\nAge:" + this.age;
    }



}