package personalpractice.personalP;

import javax.swing.*;

class StudentManagementController {

    StudentService service = new StudentService();

    public void start() {

        int option = -1;

        while (option != 0) {

            String menu = """
                    STUDENT MANAGEMENT SYSTEM
                    =========================
                    1. Add Student
                    2. Remove Student
                    3. Add subject and score
                    4. Update Student Subject
                    5. Update Student Score
                    6. View Student Result
                    7. View All Students
                    0. Exit
                    =========================
                    Enter Option:
                    """;

            try {
                String input = JOptionPane.showInputDialog(menu);
                if (input == null) return;

                option = Integer.parseInt(input);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Please enter a valid number!");
                continue;
            }

            switch (option) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> addStudentScore();
                case 4 -> updateStudentSubject();
                case 5 -> updateStudentScore();
                case 6 -> studentResult();
                case 7 -> viewAllStudent();
                case 0 -> JOptionPane.showMessageDialog(null, "Exiting...");
                default -> JOptionPane.showMessageDialog(null,
                        "Enter the right option!");
            }
        }
    }

    public void addStudent() {

        String name = JOptionPane.showInputDialog("Enter Student Name:");
        if (name == null || name.trim().length() <= 2) {
            JOptionPane.showMessageDialog(null, "Invalid name!");
            return;
        }

        try {
            int age = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter Student Age:")
            );

            if (age <= 0 || age > 50) {
                JOptionPane.showMessageDialog(null, "Invalid age!");
                return;
            }

            service.addStudent(name.trim().toUpperCase(), age);
            JOptionPane.showMessageDialog(null,
                    "Added Student successfully");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid age input!");
        }
    }

    public void removeStudent() {

        if (service.allStudent().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No student found in record");
            return;
        }

        StringBuilder list = new StringBuilder();
        int count = 1;

        for (StudentModel student : service.allStudent()) {
            list.append(count++)
                    .append(". ")
                    .append(student.getName())
                    .append("\n");
        }

        try {
            int index = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            list + "\nEnter Student S/N:"
                    )
            );

            service.removeStudent(index);
            JOptionPane.showMessageDialog(null,
                    "Student removed successfully");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid selection!");
        }
    }

    public void addStudentScore() {

        String name = JOptionPane.showInputDialog("Enter Student Name:");

        if (!service.isExist(name)) {
            JOptionPane.showMessageDialog(null,
                    "Name does not exist");
            return;
        }

        String subject = JOptionPane.showInputDialog("Enter subject:");

        try {
            int score = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter score:")
            );

            service.addSubjectScore(name, subject, score);

            JOptionPane.showMessageDialog(null,
                    "Subject and score added successfully");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score input!");
        }
    }

    public void updateStudentSubject() {

        String name = JOptionPane.showInputDialog("Enter Student Name:");

        if (!service.isExist(name)) {
            JOptionPane.showMessageDialog(null,
                    "Name not found");
            return;
        }

        String subject = JOptionPane.showInputDialog("Enter subject:");

        if (!service.subjectExist(name, subject)) {
            JOptionPane.showMessageDialog(null,
                    "Subject not found for student");
            return;
        }

        String newSubject = JOptionPane.showInputDialog("Enter new Subject:");

        if (newSubject == null || newSubject.length() < 2) {
            JOptionPane.showMessageDialog(null,
                    "Invalid subject input");
            return;
        }

        service.changeSubject(name, subject, newSubject);
        JOptionPane.showMessageDialog(null,
                "Subject updated successfully");
    }

    public void updateStudentScore() {

        String name = JOptionPane.showInputDialog("Enter Student Name:");

        if (!service.isExist(name)) {
            JOptionPane.showMessageDialog(null,
                    "Name not found");
            return;
        }

        String subject = JOptionPane.showInputDialog("Enter subject:");

        if (!service.subjectExist(name, subject)) {
            JOptionPane.showMessageDialog(null,
                    "Subject not found for student");
            return;
        }

        try {
            int score = Integer.parseInt(
                    JOptionPane.showInputDialog("Enter new score:")
            );

            service.changeScore(name, subject, score);
            JOptionPane.showMessageDialog(null,
                    "Score updated successfully");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score input!");
        }
    }

    public void studentResult() {

        String name = JOptionPane.showInputDialog("Enter Student Name:");

        if (!service.isExist(name)) {
            JOptionPane.showMessageDialog(null,
                    "Name not found in record!!");
            return;
        }

        if (service.subjectScoreInfo(name).isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Empty student score");
            return;
        }

        StringBuilder result = new StringBuilder();

        for (SubjectScore subjectScore :
                service.subjectScoreInfo(name)) {

            result.append("Subject: ")
                    .append(subjectScore.getSubject())
                    .append(" -> ")
                    .append(subjectScore.getScore())
                    .append("\n");
        }

        double average =
                service.getAverageScore(
                        service.getAllScore(name));

        result.append("\nGrade: ")
                .append(average)
                .append("\n")
                .append(service.getGrade(average));

        JOptionPane.showMessageDialog(null,
                result.toString());
    }

    public void viewAllStudent() {

        if (service.allStudent().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No student found in record");
            return;
        }

        StringBuilder list = new StringBuilder();
        int count = 1;

        for (StudentModel student :
                service.allStudent()) {

            list.append(count++)
                    .append(". ")
                    .append(student.getName())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null,
                list.toString());
    }
}
