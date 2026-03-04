import java.util.Scanner;

public class GetScores {
    public static double calcAverage(int t1, int t2, int t3, int t4, int t5) {
        return (t1 + t2 + t3 + t4 + t5) / 5;
    }
    public static String determineGrade (int mark) {
        if (mark >= 90 && mark <= 100) {
            return "A";
        } else if (mark >= 80 && mark <= 89) {
            return "B";
        } else if (mark >= 70 && mark <= 79) {
            return "C";
        } else if (mark >= 60 && mark <= 69) {
            return "D";
        } else {
            return "F";
        }
    }
}
