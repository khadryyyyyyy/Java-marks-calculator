import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Marks in subject " + i + ": ");
            int marks = sc.nextInt();
            total += marks;
            if (marks >= 40) {
                System.out.println("Subject " + i + ": Pass");
            } else {
                System.out.println("Subject " + i + ": Fail");
            }
        }
        double avg = (double) total / n;
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        if (avg >= 75) System.out.println("Grade: A");
        else if (avg >= 60) System.out.println("Grade: B");
        else if (avg >= 40) System.out.println("Grade: C");
        else System.out.println("Grade: Fail");
    }
}
