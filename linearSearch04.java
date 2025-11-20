import java.util.Scanner;

public class linearSearch04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of array: ");
        int n = scanner.nextInt();

        int[] arrayInt = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Input element " + i + " : ");
            arrayInt[i] = scanner.nextInt();
        }

        System.out.print("Input the key you want to search for: ");
        int key = scanner.nextInt();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arrayInt[i] == key) {
                System.out.println("Key found at index position: " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Sorry, Key not found");
        }

        scanner.close();
    }
}
