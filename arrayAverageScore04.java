import java.util.Scanner;

public class arrayAverageScore04 {
    public static void main (String args[]){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of student: ");
        int n = scanner.nextInt();

        int score [] = new int[n];
        double pass = 0, fail = 0;
        int passCount = 0, failCount = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the final score " + i + " : ");
            score[i] = scanner.nextInt();
        }
        for (int i = 0; i < n; i++){
            if (score[i] > 70 ) {
                pass += score[i];
                passCount++;
            } else {
                fail += score[i];
                failCount++;
            }
        }
        
        System.out.println("The average score of students passed is = "+(pass/passCount));
        System.out.println("The average score of students failed is = "+(fail/failCount));
    }
 }