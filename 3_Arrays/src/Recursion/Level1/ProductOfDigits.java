package Recursion.Level1;

public class ProductOfDigits {
    public static int prod(int n) {
        if (n % 10 == n) {
            return n;
        }

        int last = n % 10;
        n = n / 10;
        return last * prod(n);

    }

    public static void main(String[] args) {


        System.out.println(prod(1211));
    }
}