package oopClass.firstTask;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();

        User user = new User(userName);

        boolean running = true;
        while (running) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Add a problem");
            System.out.println("2. Solve a problem");
            System.out.println("3. View unsolved problems");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addProblem(user, scanner);
                    break;
                case "2":
                    solveProblem(user, scanner);
                    break;
                case "3":
                    viewUnsolvedProblems(user);
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

    }

    private static void addProblem(User user, Scanner scanner) {
        System.out.print("Enter problem name: ");
        String problemName = scanner.nextLine();

        System.out.print("Enter problem type (FINANCIAL, SPIRITUAL, EDUCATION, BUSINESS, TECHNICAL): ");
        String typeInput = scanner.nextLine().toUpperCase();

        try {
            ProblemType type = ProblemType.valueOf(typeInput);
            user.addProblem(problemName, type);
            System.out.println("Problem added successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid problem type. Problem not added.");
        }
    }

    private static void solveProblem(User user, Scanner scanner) {
        System.out.print("Enter the name of the problem to solve: ");
        String problemName = scanner.nextLine();

        user.solveProblem(problemName);
        System.out.println("Attempted to solve the problem (check unsolved list to confirm).");
    }

    private static void viewUnsolvedProblems(User user) {
        List<Problem> unsolved = user.getUnsolvedProblems();
        if (unsolved.isEmpty()) {
            System.out.println("No unsolved problems.");
        } else {
            System.out.println("Unsolved problems:");
            for (Problem userProblem : unsolved) {
                System.out.println("- " + userProblem.getName() + " (" + userProblem.getType() + ")");
            }
        }
    }
}
