import java.io.IOException;
import java.util.Scanner;

import static java.lang.System.in;

public class Prime {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        boolean isPrime = true;
        if (n >= 2) {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        } else if (n < 2) {
            System.out.println("Non-Prime Number.");
            System.exit(0);
        }

        if (isPrime)
            System.out.println("Prime Number.");
        else
            System.out.println("Non-Prime Number.");

        in.close();
    }
}
