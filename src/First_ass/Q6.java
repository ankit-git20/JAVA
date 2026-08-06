package First_ass;

import java.util.Scanner;
//Armstrong number 153
public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        int t = a, dig =0;
        while(t>0)
        {
         t /= 10;
         dig++;
        }
        t =a;
        int u =0;
        for (int i = 0; i < dig; i++) {
            u +=(int) Math.pow((t%10), 3);
            t/= 10;
        }
        if(a == u)
            System.out.println("Armstrong number.");
        else
            System.out.println("Not an Armstrong number.");
    }
}
