
import java.util.Scanner;

public class cgpa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] grade = new double[5][5];
        double[] credits = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter credit for subject " + (i + 1) + ": ");
            credits[i] = sc.nextDouble();
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter grades for student " + (i + 1));

            for (int j = 0; j < 5; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                grade[i][j] = sc.nextDouble();
            }
        }

        double totalCredits = 0;

        for (int i = 0; i < 5; i++) {
            totalCredits = totalCredits + credits[i];
        }

        for (int i = 0; i < 5; i++) {

            double sum = 0;

            for (int j = 0; j < 5; j++) {
                sum = sum + (grade[i][j] * credits[j]);
            }

            double cgpa = sum / totalCredits;

            System.out.println("CGPA of Student " + (i + 1) + ": " + cgpa);
        }
    }
}
