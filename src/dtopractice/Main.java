package dtopractice;

import java.util.ArrayList;
import java.util.List;

import static java.lang.IO.print;

public class Main {
    static void main(String[] args) {

        List<String> courses = new ArrayList<>();
        courses.add("java");
        courses.add("python");
        courses.add("c");

        print(courses.get(courses.size() - 1));

    }
}
