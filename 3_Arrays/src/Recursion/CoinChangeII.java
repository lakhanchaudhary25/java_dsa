package Recursion;

public class CoinChangeII {
    static void main() {
        int[] coins = {1,2,5};
        System.out.println(change(coins,5));
    }

    static int change(int[] coins , int amount ){
        int index = 0 ;
        return helper(coins,amount , index);
    }
    static int helper( int[] arr , int amount , int index ){
        //base case : if amount is 0 ,
        // or the amount is less than 0 means invalid path
        if( amount ==0){
            return 1 ;
        }

        if ( amount <0){
            return 0;
        }

        if(index>=arr.length){
            return 0;
        }
        //if we include that coin , means we are subtracting it from the amount
        int include= helper(arr,amount-arr[index],index);

        //if we exclude that coin , means we have moved one step ahead
        int exclude = helper(arr,amount,index+1);
        return include+exclude;
    }
}
