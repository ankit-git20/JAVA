package RECURSION;


public class Quick_Sort {
    public static void main(String[] args) {
        int[] arr = {10,5,11,1,-8,55,7210,79};
        sort(arr, 0, arr.length - 1);

        for(int i : arr)
        {
            System.out.print(i + " ");
        }

    }
    private static void sort(int[] arr, int low, int high){
        if(low >= high)
            return;

        int s = low;
        int e = high;
        int pivot = arr[e];

        while(s <= e)
        {
            while(arr[s] < pivot)
            {
                s++;
            }
            while(arr[e] > pivot)
            {
                e--;
            }

            if(s <= e)
            {
                //swap and update
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
        sort(arr, low, e);
        sort(arr, s, high);
    }
}
