
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();

        System.out.print("Enter end: ");
        int end = sc.nextInt();

        for (int n = start; n <= end; n++) {

            int temp = n;
            int digits = 0;
            int sum = 0;

            // Count digits
            int x = n;

            while (x > 0) {
                digits++;
                x = x / 10;
            }

            if (n == 0) {
                digits = 1;
            }

            // Calculate sum of powers
            while (temp > 0) {

                int digit = temp % 10;

                sum += (int) Math.pow(digit, digits);

                temp = temp / 10;
            }

            if (sum == n) {
                System.out.print(n + " ");
            }
        }

        sc.close();
    }
}
