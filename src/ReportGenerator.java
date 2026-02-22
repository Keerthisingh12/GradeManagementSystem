import java.util.*;

public class ReportGenerator {

    public static void generateReport(List<StudentGrade> students) {

        // If no students exist
        if (students.isEmpty()) {
            System.out.println("\nNo student data available.");
            return;
        }

        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        // Subject names 
        String[] subjects = {
                "Mathematics",
                "Science",
                "English",
                "Computer",
                "History"
        };

        int subjectCount = subjects.length;

        
        // SUBJECT AVERAGES
       
        System.out.println("\nSUBJECT AVERAGES:");

        for (int i = 0; i < subjectCount; i++) {

            double sum = 0;

            for (StudentGrade s : students) {
                sum += s.marks[i];
            }

            double avg = sum / students.size();

            System.out.printf(" %-12s : %.2f\n", subjects[i], avg);
        }

       
        // TOP PERFORMERS 
       
        List<StudentGrade> sorted = new ArrayList<>(students);

        sorted.sort((a, b) -> Double.compare(
                GradeCalculator.calculateAverage(b.marks),
                GradeCalculator.calculateAverage(a.marks)
        ));

        System.out.println("\nTOP PERFORMERS:");

        int rank = 1;

        for (StudentGrade s : sorted) {

            double avg = GradeCalculator.calculateAverage(s.marks);

            System.out.printf("%d. %-20s - Average: %.2f\n",
                    rank++, s.name, avg);
        }

        // GRADE DISTRIBUTION
        
        int A = 0, B = 0, C = 0, D = 0, F = 0;

        for (StudentGrade s : students) {

            String g = GradeCalculator.getGrade(
                    GradeCalculator.calculateAverage(s.marks)
            );

            switch (g) {
                case "A" -> A++;
                case "B" -> B++;
                case "C" -> C++;
                case "D" -> D++;
                default -> F++;
            }
        }

        System.out.println("\nGRADE DISTRIBUTION:");
        System.out.println(" A Grade: " + A + " students");
        System.out.println(" B Grade: " + B + " students");
        System.out.println(" C Grade: " + C + " students");
        System.out.println(" D Grade: " + D + " students");
        System.out.println(" F Grade: " + F + " students");
    }
}