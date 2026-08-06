package First_ass;

import java.util.Scanner;
//Pallindrome
public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String word = sc.next();
        String rev = "";
        word= word.toLowerCase();
        rev = rev.toLowerCase();

        for (int i = word.length()-1; i >=0 ; i--) {
            rev = rev + word.charAt(i);
        }
        if(word.equals(rev))
            System.out.println("Pallindrome.");
        else
            System.out.println("Not a Pallindrome.");
    }
}
