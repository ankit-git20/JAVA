package Second_ass;

import java.util.Scanner;

//Pallindrome check for number
public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int a = n, rev =0;
        while(a!=0)
        {
            rev = rev * 10 + a%10;
            a /= 10;
        }
        if(n == rev)
            System.out.println("Pallindrome.");
        else
            System.out.println("Not pallindrome.");
    }
}
