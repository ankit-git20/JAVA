package First_ass;

import java.util.Scanner;
//MAX of Three
public class Q3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three integer values: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int max = a;
        if(b>max)
            max = b;
        if(c>max)
            max = c;

        System.out.println(max + " is the largest of them.");

    }

}
