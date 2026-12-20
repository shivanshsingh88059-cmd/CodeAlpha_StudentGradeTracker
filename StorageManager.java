
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Base64;

public class StorageManager {

    private static final String FILE_NAME = "student_records.txt";

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
    }

    public static void save(GradeTracker tracker) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(FILE_NAME), StandardCharsets.UTF_8)) {

            writer.write("CAPACITY|" + tracker.getStudentCapacity());
            writer.newLine();

            for (String subject : tracker.getSubjects()) {
                writer.write("SUBJECT|" + encode(subject));
                writer.newLine();
            }

            for (Student s : tracker.getStudents()) {
                StringBuilder line = new StringBuilder();

                line.append("STUDENT|")
                    .append(encode(s.getStudentName()))
                    .append("|")
                    .append(encode(s.getRollNumber()))
                    .append("|");

                ArrayList<Integer> marks = s.getSubjectMarks();

                for (int i = 0; i < marks.size(); i++) {
                    if (i > 0) {
                        line.append(",");
                    }
                    line.append(marks.get(i));
                }

                writer.write(line.toString());
                writer.newLine();
            }
        }
    }

    public static GradeTracker load() throws IOException {
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return null;
        }

        ArrayList<String> lines = new ArrayList<>(
                Files.readAllLines(path, StandardCharsets.UTF_8));

        int capacity = -1;
        ArrayList<String> subjects = new ArrayList<>();

        for (String line : lines) {
            String[] parts = line.split("\\|", -1);

            if (parts[0].equals("CAPACITY") && parts.length == 2) {
                capacity = Integer.parseInt(parts[1]);
            } else if (parts[0].equals("SUBJECT") && parts.length == 2) {
                subjects.add(decode(parts[1]));
            }
        }

        if (capacity < 1 || subjects.isEmpty()) {
            throw new IOException("Invalid saved class configuration.");
        }

        GradeTracker tracker = new GradeTracker(capacity, subjects);

        for (String line : lines) {
            String[] parts = line.split("\\|", -1);

            if (parts[0].equals("STUDENT")) {

                if (parts.length != 4) {
                    throw new IOException("Invalid student record.");
                }

                String name = decode(parts[1]);
                String roll = decode(parts[2]);

                ArrayList<Integer> marks = new ArrayList<>();

                if (!parts[3].isEmpty()) {
                    for (String mark : parts[3].split(",")) {
                        marks.add(Integer.parseInt(mark));
                    }
                }

                Student student = new Student(
                        name, roll, subjects, marks);

                if (!tracker.addStudentSilently(student)) {
                    throw new IOException(
                            "Invalid saved student record.");
                }
            }
        }

        return tracker;
    }
}
