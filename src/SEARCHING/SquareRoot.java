package SEARCHING;

import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find square root for: ");
        int n = sc.nextInt();

        System.out.printf("%.3f", sqrt(n, 3));
    }

    private static double sqrt(int n, int p) {
        int low = 0, high = n;
        double root = 0.0;

        while(low <= high)
        {
            int mid = low + (high - low) / 2;
            if(mid * mid == n) {
                return mid;
            }

            if(mid * mid > n)
                high = mid - 1;
            else
                low = mid + 1;
        }
        double incr = 0.1;
        for(int i = 0; i < p; i++)
        {
            while(root * root <= n)
            {
                root += incr;
            }
            root -= incr;
            incr /= 10;
        }
        return root;
    }
}
