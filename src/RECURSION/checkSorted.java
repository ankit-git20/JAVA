package RECURSION;

import org.w3c.dom.ls.LSOutput;

public class checkSorted {
    public static void main(String[] args) {
        int[] arr = {1,3,4,6,70,80,90};
        System.out.println(sorted(arr, 0) ? "Sorted" : "Unsorted");
    }

    static boolean sorted(int[] arr, int idx){

        if(idx == arr.length - 1)
            return true;

        return arr[idx] < arr[idx + 1] && sorted(arr, idx + 1);
    }
}
