package Recursion;

public class CoinChangeI {

        static void main() {
            int[] coins = {1,2,5};
            System.out.println(change(coins,5));
        }

        static int change(int[] coins , int amount ){
            int index = 0 ;
            int ans = helper(coins,amount , index);

            return ans>=(int)1e9? -1:ans;
        }
        // never pass the PRIMITIVE variable that you will be needing in ans in recursive calls
    // as its pass by value so new value is passed everytime and get the wrong answer
        static int helper( int[] arr , int amount , int index){
            //base case : if amount is 0 ,
            // or the amount is less than 0 means invalid path
            if( amount ==0){
                return 0 ;
            }

            if ( amount <0){
                return (int) 1e9;// its the infinity case the 1e9
            }

            if(index>=arr.length){
                return (int) 1e9;
            }
            //if we include that coin , means we are subtracting it from the amount
            int include= 1+ helper(arr,amount-arr[index],index);

            //if we exclude that coin , means we have moved one step ahead
            int exclude = helper(arr,amount,index+1);
            return Math.min(include, exclude);
        }
    }


