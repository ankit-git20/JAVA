package SEARCHING;

import java.util.Scanner;

public class NewtonRaphsonSQRT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to find Square root using Newton-Raphson Method: ");
        int n = sc.nextInt();
        System.out.printf("%.3f", Sqrt(n));
    }

    private static double Sqrt(int n) {
        double x = n;
        double root;

        while(true)
        {
            //formula
            root = 0.5 * (x + (n/x));

            if(Math.abs(root - x) < 0.01)//absolute error comparision
                break;

            x = root;
        }
        return root;
    }
}
