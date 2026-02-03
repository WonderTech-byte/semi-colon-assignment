package oopClass.firstTask;

public class Problem {
    private String name;
    private String description;
    private ProblemType type;
    private boolean isSolved;

    public Problem(String name, ProblemType type){
        this.name = name;
        this.type = type;
        this.isSolved = false;
    }


    public void problemSolved(boolean solved) {
        this.isSolved = solved;
    }

    public boolean isSolved() {
        return this.isSolved;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type.toString();
    }

    public void setType(ProblemType type) {
        this.type = type;
    }
}
