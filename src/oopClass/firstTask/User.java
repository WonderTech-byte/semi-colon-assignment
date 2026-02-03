package oopClass.firstTask;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private List<Problem> problems = new ArrayList<>();

    User(String name){
        this.name = name;
    }

    public void addProblem(String name, ProblemType type){
        validateProblemType(type);
        problems.add( new Problem(name, type));
    }

    public void solveProblem(String problemName){
        for(Problem problem: problems){
            if(problem.getName().equals(problemName)){
                problem.problemSolved(true);
            }
        }
    }

    public List<Problem> getUnsolvedProblems(){
        List<Problem> unsolvedProblems = new ArrayList<>();
        for(Problem problem: problems){
            if(!problem.isSolved()){
                unsolvedProblems.add(problem);
            }
        }return unsolvedProblems;
    }

    private void validateProblemType(ProblemType type){
       if (type == null ){
           throw new IllegalArgumentException("Invalid problem type");
       }
    }
}
