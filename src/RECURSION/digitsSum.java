package RECURSION;

public class digitsSum {
    public static void main(String[] args) {
        int n = 5555;
        System.out.println(dSum(n, 0));
    }

    private static int dSum(int n, int sum) {
        if(n <= 0) {
            return sum;
        }
        sum += n % 10;

        return dSum(n / 10,sum);
    }
}
