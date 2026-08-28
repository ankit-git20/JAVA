package RECURSION;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the nth Fibonacci number to find: ");
        int n = sc.nextInt();
        int ans = fibonacci(n);
        System.out.println(n + "th Fibonacci is: " + ans);
    }

    private static int fibonacci(int n) {
       if(n < 2)//Base condition
       {
           return n;
       }
        else {
            return fibonacci(n - 1) + fibonacci(n - 2); //Recurrence relation
        }
    }
}
