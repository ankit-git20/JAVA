package STRING;

import java.util.Scanner;

public class Pallindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word: ");
        String word = sc.next();
        boolean pallindrome = true;

        int i = 0;
        int j =word.length() - 1;

        while(i < j)
        {
            if(word.charAt(i) != word.charAt(j)){
                pallindrome = false;
                break;
            }
            i++;
            j--;
        }
        System.out.println(pallindrome);
    }
}
