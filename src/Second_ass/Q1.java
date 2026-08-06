package Second_ass;

import java.util.Scanner;

//Subtract product and sum of digits
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int a = sc.nextInt();
        int t = a, pro = 1, sum =0;
        //product
        while(t>0)
        {
            int dig = t%10;
            pro *= dig;
            sum  += dig;
            t /= 10;
        }
        System.out.println("Difference is "+ (pro - sum));

    }
}
