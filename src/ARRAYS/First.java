package ARRAYS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class First {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str); //simple string
        //we need to make an array of that string using a parameter
        String[] sstr = str.split(" ", 3);
        System.out.println(Arrays.toString(sstr));


    }

}
