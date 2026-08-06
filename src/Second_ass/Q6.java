package Second_ass;

import java.util.Scanner;

//Sum of two integer using BITWISE OP
public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        int x= a, y = b;
        while(b != 0)
        {
            int carry = a & b;
            a = a ^ b;
            b = carry << 1;
        }
        System.out.printf("The sum of %d and %d is: %d.", x,y,a);
    }
}