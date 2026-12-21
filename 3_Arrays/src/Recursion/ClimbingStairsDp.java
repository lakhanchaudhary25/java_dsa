package Recursion;

import java.util.Arrays;

public class ClimbingStairsDp {
    static void main() {
        System.out.println(climb(50));
    }
    static int climb(int n ){
        int[] memo = new int[n+1];
        Arrays.fill(memo,-1);
        return helper(n , memo);

    }

    static int helper( int n , int[] memo ){

        if( n<=2) return n;

        if(memo[n]!=-1){
            return memo[n];
        }

        memo[n] = helper(n-1,memo)+helper(n-2,memo);

        return memo[n];

    }
}
