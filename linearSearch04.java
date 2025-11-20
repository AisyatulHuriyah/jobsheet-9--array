import java.util.Scanner;

public class linearSearch04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arrayInt = {34, 18, 26, 48, 72, 20, 56, 63};
        int key = 20;
        int result = 0;

        for (int i = 0; 1 < arrayInt.length; i++) {
            if (arrayInt[i] == key) {
                result = i;
                break;
            }
        }
        System.out.println("The key in the array is located at index position : " + result);

        scanner.close();
    }
}
