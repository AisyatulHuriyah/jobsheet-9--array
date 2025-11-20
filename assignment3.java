import java.util.Scanner;

public class assignment3 {
    public static void main(String[] args) {
        String[] menu = {"Fried Rice", "Fried Noodles", "Toasted Breaad", "Fried Potatoes", "Teh Tarik","Cappuccino","Chocolate Ice"};
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu items : ");
        for (String item : menu) System.out.println(" - " + item);

        System.out.print("\nEnter item to search : ");
        String key = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(key.trim())) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Item found : " + key);
        } else {
            System.out.println(key + " is NOT on the menu.");
        }

        sc.close();
    }
}
