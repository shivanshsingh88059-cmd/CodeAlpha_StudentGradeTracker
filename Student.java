
import java.util.ArrayList;

public class Student {
    private String studentName;
    private String rollNumber;
    private ArrayList<String> subjectNames;
    private ArrayList<Integer> subjectMarks;

    public Student(String studentName, String rollNumber,
                   ArrayList<String> subjectNames,
                   ArrayList<Integer> subjectMarks) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.subjectNames = new ArrayList<>(subjectNames);
        this.subjectMarks = new ArrayList<>(subjectMarks);
    }

    public String getStudentName() {
        return studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public ArrayList<String> getSubjectNames() {
        return new ArrayList<>(subjectNames);
    }

    public ArrayList<Integer> getSubjectMarks() {
        return new ArrayList<>(subjectMarks);
    }

    public int calculateTotalMarks() {
        int total = 0;
        for (int mark : subjectMarks) {
            total += mark;
        }
        return total;
    }

    public double calculateAverageMarks() {
        if (subjectMarks.isEmpty()) return 0;
        return (double) calculateTotalMarks() / subjectMarks.size();
    }

    public int getHighestMark() {
        int highest = 0;
        for (int mark : subjectMarks) {
            if (mark > highest) highest = mark;
        }
        return highest;
    }

    public int getLowestMark() {
        int lowest = 100;
        for (int mark : subjectMarks) {
            if (mark < lowest) lowest = mark;
        }
        return lowest;
    }
}
