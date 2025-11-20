import java.util.Scanner;
public class assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students : ");
        int n = sc.nextInt();
        int[] grades = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Input grade for student " + (i+1) + " : ");
            grades[i] = sc.nextInt();
        }

        int total = 0;
        int highest = grades[0];
        int lowest = grades[0];

        for (int g : grades) {
            total += g;
            if (g > highest) {
                highest = g;
            }
            if (g < lowest) {
                lowest = g;
            }
        }

        double avg = (double) total / n;

        System.out.println("\n--- All Grades Entered ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Grade for student " + (i + 1) + " : " + grades[i]);
        }


        System.out.println("\nAverage : " + avg);
        System.out.println("Highest : " + highest);
        System.out.println("Lowest : " + lowest);
    }
}
