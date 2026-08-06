package Second_ass;

import java.util.Scanner;
//Factorial 4! = 1*2*3*4=24
public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if(n==0 || n== 1){
            System.out.println("Factorial is: 1");
            System.exit(0);
        }
        StringBuilder wrd = new StringBuilder();
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            wrd.append(i);
            fact *= i;
            if(i<n) {
                wrd.append(" * ");
            }
        }
        System.out.printf(n+"! = "+wrd.toString() +" = " + fact);
    }
}
