package Recursion.Level1;

public class ReverseANumber {
     static  int sum =0 ;
    public static void rev(int n){
        if(n==0){
            return ;
        }

        int rem = n%10;
        sum=sum*10+rem;
       rev(n/10);
    }

    static void main() {
rev(123);
        System.out.println(sum);
    }
}
