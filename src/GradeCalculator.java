public class GradeCalculator {

    // Calculate average marks of one student
    public static double calculateAverage(double[] marks) {

        double sum = 0;
        // add each subject mark
        for (double m : marks) {
            sum += m;   
        }

        return sum / marks.length;
    }   

    // Decide grade based on average
    public static String getGrade(double avg) {

        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }
}
