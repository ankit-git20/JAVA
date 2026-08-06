package Third_ass;

public class Q2 {
    //Finding index of an element from INFINITE SORTED ARRAY

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91, 105, 130, 155, 178, 201, 245, 300};
        int target = 178, size = 0;
        int l = 0,h = 1;
        while(target > arr[h]) {
                size = h - l + 1;
                l = h + 1;
                h = h + size * 2;
        }

        System.out.println(BS(arr, target, l,h));
    }
    public static int BS(int[] arr, int target, int low, int high)
    {
        while(low<=high)
        {
            int mid = low + (high - low)/2;
            if(target == arr[mid]) {
                return mid;
            }
            if(target < arr[mid])
                high = mid -1;
            else
                low = mid + 1;
        }
        return -1;
    }
}
