package RECURSION;

public class revNum {
    public static void main(String[] args) {
        int n = 8273897;
        System.out.println(rev(n, 0));
    }

    static int rev(int n, int reverse){

        if(n == 0)
            return reverse;

        reverse = reverse * 10 + (n % 10);
        return rev(n / 10, reverse);
    }
}
