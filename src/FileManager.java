//This class saves student data to file and loads it back when program starts.
import java.io.*;
import java.util.*;

public class FileManager {

    // File location where data will be stored
    private static final String FILE_PATH = "data/students.txt";

    // Save all students to file
    public static void saveStudents(List<StudentGrade> students) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            for (StudentGrade s : students) {

                writer.print(s.name);

                // save marks separated by commas
                for (double m : s.marks) {
                    writer.print("," + m);
                }

                writer.println();
            }

           

        } catch (Exception e) {
            System.out.println("⚠ Error while saving data.");
        }
    }

    // Load students from file when program starts
    public static List<StudentGrade> loadStudents() {

        List<StudentGrade> students = new ArrayList<>();

        try {

            File file = new File(FILE_PATH);

            // if file doesn't exist yet, return empty list
            if (!file.exists()) return students;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] parts = line.split(",");

                String name = parts[0];

                double[] marks = new double[parts.length - 1];

                for (int i = 1; i < parts.length; i++) {
                    marks[i - 1] = Double.parseDouble(parts[i]);
                }

                students.add(new StudentGrade(name, marks));
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("⚠ Error while loading data.");
        }

        return students;
    }
}
