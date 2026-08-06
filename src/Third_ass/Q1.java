package Third_ass;

import java.sql.SQLOutput;
import java.util.Scanner;
//FINDING CEALING OF THE NUMBER USING BINARY SEARCH
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in sorted order: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Put the target element: ");
        int key = sc.nextInt();

        //binary search with modification
        int l = 0, h = arr.length-1;
        boolean asc = arr[l] <= arr[h];

        int mid =0;
        while(l<=h) {
             mid = l + (h - l) / 2;
            if (arr[mid] == key) {
                System.out.println("Cealing of the number is: " + arr[mid]);
                return;
            }
            if (asc)
            {
                if (arr[mid] > key)
                    h = mid - 1;
                else
                    l = mid + 1;

            }
            else
            {
                if (arr[mid] < key)
                    h = mid - 1;
                else
                    l = mid + 1;
            }
        }
        if (asc) {
            if (l == arr.length) {
                System.out.println("Ceiling doesn't exist");
            } else {
                System.out.println("Ceiling of the number is: " + arr[l]);
            }
        }
        else
        {
            if (h < 0) {
                System.out.println("Ceiling doesn't exist");
            } else {
                System.out.println("Ceiling of the number is: " + arr[h]);
            }
        }

        sc.close();
    }
}
