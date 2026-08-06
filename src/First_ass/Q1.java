package First_ass;

import java.util.Scanner;
//checking ODD EVEN
public class Q1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        if(a%2 ==0)
            System.out.println("Even");
        else
            System.out.println("Odd");

    }
}
