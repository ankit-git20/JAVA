package Second_ass;

import java.util.Scanner;

//HCF and LCM
public class Q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b =sc.nextInt();
        int pro = a*b;
        //HCF
        while(b !=0)
        {
            int rem = a%b;
            a = b;
            b = rem;
        }
        System.out.println("HCF is "+ a + "\nLCM is "+ (pro/a));
    }
}
