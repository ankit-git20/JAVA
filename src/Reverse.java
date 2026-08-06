import java.util.Scanner;
//reverse of a number
public class Reverse {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number:\n");
        int a = scan.nextInt();
        int dig =0, rev =0, t =a;

       while(t>0)
       {
           dig = t%10;
           t /=10;
           rev = rev *10 + dig;
       }
        System.out.println(rev);
    }
}
