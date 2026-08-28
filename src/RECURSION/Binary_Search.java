package RECURSION;

public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = {2,3,5,8,9,17,21};
        int target = 9;
        int low = 0, high = arr.length - 1;
        int ans = binaryS(arr,target,low, high);
        if(ans == -1)
            System.out.println("Not found");
        else
            System.out.println("Found at index: " + ans);
    }

    private static int binaryS(int[] arr, int target, int low, int high) {
        if(low > high)
             return -1;
        int mid = low + (high - low)/2;
        if(target == arr[mid])
        {
            return mid;
        } else if (target > arr[mid]) {
           return binaryS(arr, target,mid + 1, high);
        }
        else{
           return binaryS(arr, target, low, mid - 1);
        }
    }
}
