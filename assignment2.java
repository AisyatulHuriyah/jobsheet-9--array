import java.util.Scanner;

public class assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of orders : ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        double[] prices = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of food / drink for order " + (i+1) + " : ");
            names[i] = sc.nextLine();
            System.out.print("Enter price for \"" + names[i] + ": ");
            prices[i] = sc.nextDouble();
            sc.nextLine();
        }

        double total = 0;
        System.out.println("\nOrders placed: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d. %s - %.2f%n", i+1, names[i], prices[i]);
            total += prices[i];
        }

        System.out.printf("Total cost = %.2f%n", total);

        sc.close();
    }
    
}
