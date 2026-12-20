
import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    private static int readInt(Scanner sc, String message,
                               int min, int max) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();

                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                sc.nextLine();
            }

            System.out.println("Invalid input. Enter a number between "
                    + min + " and " + max + ".");
        }
    }

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        GradeTracker tracker = StorageManager.load();

        System.out.println("\n===== STUDENT GRADE TRACKER =====");

        if (tracker == null) {

            System.out.println("Configure your class first.");

            int capacity = readInt(sc,
                    "Enter student capacity: ", 1, 500);

            int count = readInt(sc,
                    "Enter number of subjects: ", 1, 20);

            ArrayList<String> subjects = new ArrayList<>();

            for (int i = 0; i < count; i++) {

                String subject;

                while (true) {

                    System.out.print("Enter subject " + (i + 1) + ": ");
                    subject = sc.nextLine().trim();

                    boolean duplicate = false;

                    for (String existing : subjects) {
                        if (existing.equalsIgnoreCase(subject)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (subject.isEmpty()) {
                        System.out.println("Subject cannot be empty.");
                    } else if (duplicate) {
                        System.out.println("Subject already exists.");
                    } else {
                        break;
                    }
                }

                subjects.add(subject);
            }

            tracker = new GradeTracker(capacity, subjects);
            StorageManager.save(tracker);

            System.out.println("Class configuration saved.");

        } else {

            System.out.println("Saved class configuration loaded.");
            System.out.println("Existing students: "
                    + tracker.getStudents().size());
        }

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Display Class Average");
            System.out.println("4. Highest and Lowest Student");
            System.out.println("5. Class Summary Report");
            System.out.println("6. Exit");

            choice = readInt(sc, "Enter your choice: ", 1, 6);

            switch (choice) {

                case 1:

                    String name;

                    do {
                        System.out.print("Enter student name: ");
                        name = sc.nextLine().trim();

                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                        }

                    } while (name.isEmpty());

                    System.out.print("Enter roll number: ");
                    String roll = sc.nextLine().trim();

                    ArrayList<Integer> marks = new ArrayList<>();
                    ArrayList<String> studentSubjects = tracker.getSubjects();

                    for (String subject : studentSubjects) {

                        int mark = readInt(sc,
                                "Enter marks in " + subject + " (0-100): ",
                                0, 100);

                        marks.add(mark);
                    }

                    Student student = new Student(
                            name, roll, studentSubjects, marks);

                    if (tracker.addStudent(student)) {
                        StorageManager.save(tracker);
                        System.out.println("Student record saved permanently.");
                    }

                    break;

                case 2:

                    tracker.displayStudents();
                    break;

                case 3:

                    tracker.displayClassAverage();
                    break;

                case 4:

                    Student highest = tracker.getHighestScoringStudent();
                    Student lowest = tracker.getLowestScoringStudent();

                    if (highest == null) {
                        System.out.println("No students available.");
                    } else {

                        System.out.println("Highest: "
                                + highest.getStudentName()
                                + " | Total: "
                                + highest.calculateTotalMarks());

                        System.out.println("Lowest: "
                                + lowest.getStudentName()
                                + " | Total: "
                                + lowest.calculateTotalMarks());
                    }

                    break;

                case 5:

                    tracker.displaySummaryReport();
                    break;

                case 6:

                    System.out.println(
                            "Thank you for using Student Grade Tracker!");
                    break;
            }

        } while (choice != 6);

        sc.close();
    }
}
