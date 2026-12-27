package RECURSION;

import java.util.ArrayList;

public class inPlace_Merge_Sort {

    public static void main(String[] args) {
        int[] nums = {23,55,2,-1,567,32};
        mergeSort(nums, 0, nums.length);

        for(int i : nums)
        {
            System.out.print(i + " ");
        }

    }
        private static void mergeSort(int[] arr, int low, int high)
        {

            int mid = low + (high - low) / 2;

            if (high - low <= 1)
                return;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid , high);

            merge(arr, low, mid, high);
        }

        private static void merge(int[] arr, int low, int mid, int e) {
            int i = low;
            ArrayList<Integer> list = new ArrayList<>();

            int j = mid;

            while (i < mid && j < e) {
                if (arr[i] <= arr[j]) {
                    list.add(arr[i++]);
                } else {
                    list.add(arr[j++]);
                }
            }

            while (i < mid) {
                list.add(arr[i++]);
            }

            while (j < e) {
                list.add(arr[j++]);
            }

            for (int p = 0; p < list.size(); p++) {
                arr[low + p] = list.get(p);
            }
        }
    }

