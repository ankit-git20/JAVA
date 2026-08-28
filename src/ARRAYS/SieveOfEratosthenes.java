package ARRAYS;

import java.util.Scanner;

public class SieveOfEratosthenes { // more Optimized O(n log log n)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        boolean[] primes = new boolean[n + 1];
        Sieve(n,primes);
    }

    // if primes[i] is false then it is a prime number : Assumed
    private static void Sieve(int n, boolean[] primes) {
        for(int i = 2; i * i <= n; i++)
        {
            if(!primes[i])
            {
                for (int j = i * i; j <= n ; j += i) {
                    primes[j] = true;
                }
            }
        }
        int count = 0;
        for (int i = 2; i < n + 1; i++) {
            if(!primes[i]) {
                System.out.print(i + " ");
                count++;
            }
        }
        System.out.printf("\nTotal Prime numbers from 0 to %d is: %d", n, count);
    }
}
