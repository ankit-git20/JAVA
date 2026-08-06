package Third_ass;

import java.util.Arrays;

public class Q3 {
    public static void main(String[] args) {

        //Cyclic Sort


        int[] arr = {7,4,3,6,2,1,5};

        int i =0;
        while(i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] != arr[correct]) {
                //swap
                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            }
            else
                i++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
