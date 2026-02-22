import java.util.*;

public class GradeManagementSystem {

    private static Scanner sc = new Scanner(System.in);
    private static List<StudentGrade> students = FileManager.loadStudents();

    private static final String[] SUBJECTS = {
            "Mathematics",
            "Science",
            "English",
            "Computer",
            "History"
    };

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("    GRADE MANAGEMENT SYSTEM");
        System.out.println("=================================");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            FileManager.saveStudents(students);
            
        }));

        while (true) {

            showMenu();

            int choice = getValidInt(1, 7);

            switch (choice) {

                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> showAverages();
                case 5 -> showTopPerformers();
                case 6 -> ReportGenerator.generateReport(students);
                case 7 -> exitSystem();
            }
        }
    }

    // main menu 
    private static void showMenu() {

        System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Student Marks");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Calculate Averages");
        System.out.println("5. Find Top Performers");
        System.out.println("6. Generate Report");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    // add student 
    private static void addStudent() {

        String name = getValidName("\nEnter student name: ");

        double[] marks = new double[SUBJECTS.length];

        System.out.println("Enter marks (0-100):");

        for (int i = 0; i < SUBJECTS.length; i++) {

            System.out.print(SUBJECTS[i] + ": ");
            marks[i] = getValidMark();
        }

        students.add(new StudentGrade(name, marks));

        System.out.println(" Student added successfully!");
    }

    //view student
    private static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n=== ALL STUDENTS ===");

        System.out.printf(
                "%-20s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "Student Name",
                "Math",
                "Science",
                "English",
                "Computer",
                "History",
                "Average"
        );

        System.out.println("------------------------------------------------------------------------------------");

        for (StudentGrade s : students) {

            // average 
            double avg = GradeCalculator.calculateAverage(s.marks);

            System.out.printf(
                    "%-20s %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f\n",
                    s.name,
                    s.marks[0],
                    s.marks[1],
                    s.marks[2],
                    s.marks[3],
                    s.marks[4],
                    avg
            );
        }
    }

    //show average 
    private static void showAverages() {

        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n=== STUDENT AVERAGES ===");

        for (StudentGrade s : students) {

            double avg = GradeCalculator.calculateAverage(s.marks);
            String grade = GradeCalculator.getGrade(avg);

            System.out.printf("%-20s : Average = %.2f, Grade = %s\n",
                    s.name, avg, grade);
        }
    }

    // top performer
    private static void showTopPerformers() {

        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        List<StudentGrade> sorted = new ArrayList<>(students);

        sorted.sort((a, b) -> Double.compare(
                GradeCalculator.calculateAverage(b.marks),
                GradeCalculator.calculateAverage(a.marks)
        ));

        System.out.println("\n=== TOP PERFORMERS ===");

        int rank = 1;

        for (StudentGrade s : sorted) {

            double avg = GradeCalculator.calculateAverage(s.marks);

            System.out.printf("%d. %-20s - Average: %.2f\n",
                    rank++, s.name, avg);
        }
    }

    // search student 
    private static void searchStudent() {

       String search = getValidName("\nEnter student name to search: ");
       
        for (StudentGrade s : students) {

            if (s.name.equalsIgnoreCase(search)) {

                double avg = GradeCalculator.calculateAverage(s.marks);
                String grade = GradeCalculator.getGrade(avg);

                System.out.println("Student Found!");
                System.out.println("Name  : " + s.name);
                System.out.printf("Avg   : %.2f\n", avg);
                System.out.println("Grade : " + grade);
                return;
            }
        }

        System.out.println(" Student not found.");
    }

    //exit 
    private static void exitSystem() {

        System.out.println("Goodbye!");
        System.exit(0);
    }

    // validate choice 
    private static int getValidInt(int min, int max) {

        while (true) {
            try {

                int val = Integer.parseInt(sc.nextLine());

                if (val >= min && val <= max)
                    return val;

            } catch (Exception ignored) {}

            System.out.print("Enter valid option (" + min + "-" + max + "): ");
        }
    }

    // validate name 
    private static String getValidName(String prompt) {

    while (true) {

        System.out.print(prompt);
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            continue;
        }

        // allow letters and spaces only
        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Name must contain only letters and spaces.");
            continue;
        }

        return name;
    }
}
    // validate marks
    private static double getValidMark() {

        while (true) {
            try {

                double m = Double.parseDouble(sc.nextLine());

                if (m >= 0 && m <= 100)
                    return m;

            } catch (Exception ignored) {}

            System.out.print("Invalid mark. Enter between 0 and 100: ");
        }
    }
}