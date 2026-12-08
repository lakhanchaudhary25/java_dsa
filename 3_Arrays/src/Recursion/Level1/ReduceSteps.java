package Recursion.Level1;



public class ReduceSteps {

    public static int reduce(int n){
        return helper(n, 0);
    }

    static int helper(int n, int s){

        if(n==0){
            return s;

        }

        if(n%2==0){
            return helper(n/2,++s);
        }
        else return helper(n-1,++s);

    }

    static void main() {
        System.out.println(reduce(14));
    }
}
