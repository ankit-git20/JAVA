package RECURSION;

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        //Eucladian Algorithm
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = gcd(a,b);
        System.out.printf("The HCF of %d and %d is: %d", a, b, n);
        // LCM
        int m = (a * b) / n;
        System.out.printf("\nThe LCM of %d and %d is: %d", a, b, m);
    }

    private static int gcd(int a, int b) {
        if(b == 0)
        {
            return a;
        }
        return gcd(b, a % b);
    }
}
