package Recursion;

public class PartitionEqualSumSetDp {
    //now its a pure recursive solution
    // means its running 2 calls for each element again and again
    // so the complexity goes to 2^n
    //so lets use a memo[i][j] array to help it use dp
    // because dp is all about recursion and memorization

    static void main() {
        int[] arr = { 1,5,11,5};
        System.out.println(set(arr));
    }
    static boolean set(int[] nums){

        int sum = 0;
        for( int num : nums ){
            sum+=num;
        }

        // ham odd sum ko 2 equal parts me divide hi nhi kar sakte
        if(sum%2!=0){
            return false;
        }
        int index = 0;
        int target = sum/2;
        Boolean[][] memo = new Boolean[target+1][nums.length];
        return helper(nums,index, target,memo);
    }
    // now ham use karenge include / exclude wala pattern
    // so index hame help karega agge select karne mei and ham ek baar include karke target tak pochenge
    // and ek baar exclude karke
    static boolean helper( int[] nums  , int index, int target, Boolean[][] memo){
        if( target<0|| index>nums.length-1){
            return false;
        }

        if( target==0){
            return true;
        }

        if(memo[target][index]!=null){
            return memo[target][index];}


        memo[target][index] =
                helper(nums, index + 1, target - nums[index], memo)
                        || helper(nums, index + 1, target, memo);


        return memo[target][index];
    }
}
