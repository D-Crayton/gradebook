import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Enter the first test score: ");
        int t1 = input.nextInt();
        System.out.println("Enter the second test score: ");
        int t2 = input.nextInt();
        System.out.println("Enter the third test score: ");
        int t3 = input.nextInt();
        System.out.println("Enter the fourth test score: ");
        int t4 = input.nextInt();
        System.out.println("Enter the fifth test score: ");
        int t5 = input.nextInt();

        System.out.println("Here are the grades and the average:");
        System.out.println("Test 1: " + GetScores.determineGrade(t1));
        System.out.println("Test 2: " + GetScores.determineGrade(t2));
        System.out.println("Test 3: " + GetScores.determineGrade(t3));
        System.out.println("Test 4: " + GetScores.determineGrade(t4));
        System.out.println("Test 5: " + GetScores.determineGrade(t5));

        double average = GetScores.calcAverage(t1, t2, t3, t4, t5);
        System.out.printf("Average score: %.2f%n", average);
        System.out.println("Average Letter Grade: " + GetScores.determineGrade((int)Math.round(average)));

        input.close(); }
}
