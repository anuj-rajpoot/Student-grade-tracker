
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Double> marks;

    Student(String name, ArrayList<Double> marks) {
        this.name = name;
        this.marks = marks;
    }

    double getAverage() {
        double sum = 0;

        for (double mark : marks) {
            sum += mark;
        }

        return sum / marks.size();
    }

    double getHighest() {
        double highest = marks.get(0);

        for (double mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    double getLowest() {
        double lowest = marks.get(0);

        for (double mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    String getGrade() {
        double average = getAverage();

        if (average >= 90)
            return "A+";
        else if (average >= 80)
            return "A";
        else if (average >= 70)
            return "B";
        else if (average >= 60)
            return "C";
        else if (average >= 50)
            return "D";
        else
            return "F";
    }
}

public class StudentGradeTracker {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        ArrayList<Double> marks = new ArrayList<>();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        if (subjects <= 0) {
            System.out.println("Number of subjects must be positive.");
            return;
        }
        for (int i = 1; i <= subjects; i++) {
            double mark;

            do {
                System.out.print("Enter marks for subject " + i + " (0-100): ");
                mark = sc.nextDouble();

                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }
            } while (mark < 0 || mark > 100);

            marks.add(mark);
        }

        sc.nextLine();

        students.add(new Student(name, marks));
        System.out.println("Student added successfully!");
    }

    static void displayReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student s : students) {
            System.out.println("\nStudent Name: " + s.name);
            System.out.println("Marks: " + s.marks);
            System.out.printf("Average: %.2f%n", s.getAverage());
            System.out.println("Highest Marks: " + s.getHighest());
            System.out.println("Lowest Marks: " + s.getLowest());
            System.out.println("Grade: " + s.getGrade());
        }

        System.out.println("\n==================================");
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}