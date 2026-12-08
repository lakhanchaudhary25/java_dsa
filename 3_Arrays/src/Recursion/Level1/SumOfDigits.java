package Recursion.Level1;

public class SumOfDigits
{
    public static int sum(int n ){
        if(n==1){
            return 1;
        }

        int last = n%10;
        n = n/10;
        return last +sum(n);

    }
    public static void main(String[] args) {



        System.out.println(sum(1211));
    }
}

