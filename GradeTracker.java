
import java.util.ArrayList;

public class GradeTracker {
    private ArrayList<Student> students;
    private ArrayList<String> subjects;
    private int studentCapacity;

    public GradeTracker(int capacity, ArrayList<String> subjects) {
        this.studentCapacity = capacity;
        this.subjects = new ArrayList<>(subjects);
        this.students = new ArrayList<>();
    }

    public int getStudentCapacity() {
        return studentCapacity;
    }

    public ArrayList<String> getSubjects() {
        return new ArrayList<>(subjects);
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public boolean addStudent(Student student) {
        return addStudent(student, true);
    }

    public boolean addStudentSilently(Student student) {
        return addStudent(student, false);
    }

    private boolean addStudent(Student student, boolean showMessage) {
        if (student == null ||
            student.getStudentName().trim().isEmpty() ||
            student.getRollNumber().trim().isEmpty()) {
            if (showMessage) {
                System.out.println("Name and roll number cannot be empty.");
            }
            return false;
        }

        if (students.size() >= studentCapacity) {
            if (showMessage) {
                System.out.println("Student capacity reached.");
            }
            return false;
        }

        for (Student existing : students) {
            if (existing.getRollNumber().equalsIgnoreCase(
                    student.getRollNumber().trim())) {
                if (showMessage) {
                    System.out.println("Student already exists.");
                }
                return false;
            }
        }

        if (!student.getSubjectNames().equals(subjects) ||
            student.getSubjectMarks().size() != subjects.size()) {
            if (showMessage) {
                System.out.println("Invalid subject or marks data.");
            }
            return false;
        }

        for (int mark : student.getSubjectMarks()) {
            if (mark < 0 || mark > 100) {
                if (showMessage) {
                    System.out.println("Marks must be between 0 and 100.");
                }
                return false;
            }
        }

        students.add(student);

        if (showMessage) {
            System.out.println("Student added successfully.");
        }

        return true;
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            System.out.println("\nName: " + s.getStudentName());
            System.out.println("Roll Number: " + s.getRollNumber());

            for (int i = 0; i < subjects.size(); i++) {
                System.out.println(subjects.get(i) + ": " +
                        s.getSubjectMarks().get(i));
            }

            System.out.println("Total: " + s.calculateTotalMarks());
            System.out.printf("Average: %.2f%n",
                    s.calculateAverageMarks());
        }
    }

    public void displayClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No students available to calculate average marks.");
            return;
        }

        double total = 0;
        for (Student s : students) {
            total += s.calculateAverageMarks();
        }

        System.out.printf("Class Average: %.2f%n",
                total / students.size());
    }

    public Student getHighestScoringStudent() {
        if (students.isEmpty()) return null;

        Student highest = students.get(0);
        for (Student s : students) {
            if (s.calculateTotalMarks() >
                    highest.calculateTotalMarks()) {
                highest = s;
            }
        }
        return highest;
    }

    public Student getLowestScoringStudent() {
        if (students.isEmpty()) return null;

        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.calculateTotalMarks() <
                    lowest.calculateTotalMarks()) {
                lowest = s;
            }
        }
        return lowest;
    }

    public void displaySummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students available for the report.");
            return;
        }

        int totalMarks = 0;
        int highestIndividualMark = 0;
        int lowestIndividualMark = 100;

        for (Student s : students) {
            totalMarks += s.calculateTotalMarks();

            highestIndividualMark = Math.max(
                    highestIndividualMark, s.getHighestMark());

            lowestIndividualMark = Math.min(
                    lowestIndividualMark, s.getLowestMark());
        }

        Student topper = getHighestScoringStudent();
        Student lowestStudent = getLowestScoringStudent();

        System.out.println("\n========== CLASS SUMMARY REPORT ==========");
        System.out.println("Registered Students: " + students.size());
        System.out.println("Student Capacity: " + studentCapacity);
        System.out.println("Subjects: " + subjects);
        System.out.println("Total Marks Obtained: " + totalMarks);

        displayClassAverage();

        System.out.println("Topper: " + topper.getStudentName());
        System.out.println("Topper's Total: " + topper.calculateTotalMarks());

        System.out.println("Lowest Total: " +
                lowestStudent.calculateTotalMarks());
        System.out.println("Lowest Scoring Student: " +
                lowestStudent.getStudentName());

        System.out.println("Highest Individual Mark: " +
                highestIndividualMark);
        System.out.println("Lowest Individual Mark: " +
                lowestIndividualMark);

        System.out.println("===========================================");
    }
}
