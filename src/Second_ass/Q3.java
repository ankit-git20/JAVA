package Second_ass;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values for n and r: ");
        int n = sc.nextInt(), r = sc.nextInt();

        //nCr
        int a = fact(n)/(fact(r)*fact(n-r));
        //nPr
        int b = fact(n)/(fact(n-r));
        System.out.println("nPr is "+ b+ "\n" + "nCr is "+ a);

    }

    public static int fact(int n) {

        int f =1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }
}
