package First_ass;

import java.util.Scanner;
//Fibonacci
public class Q4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the term upto series: ");
        int n = sc.nextInt();
        int f_term = 0, s_term = 1;
        System.out.println("Fibonacci series is: ");
        if(n == 1){
            System.out.println(f_term);
            System.exit(0);
        }
        if(n == 2){
            System.out.println(f_term + "\t" + s_term);
            System.exit(0);
        }
        if(n>=3)
        {
            System.out.print(f_term + "\t" + s_term);
            for (int i = 2; i < n; i++) {
                int t = f_term + s_term;
                f_term = s_term;
                s_term = t;
                System.out.print("\t"+ t);
            }
        }

    }
}
