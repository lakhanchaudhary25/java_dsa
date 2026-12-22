package Recursion;

public class PartitionEqualSumSet {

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
        return helper(nums,index, target);
    }
    // now ham use karenge include / exclude wala pattern
    // so index hame help karega agge select karne mei and ham ek baar include karke target tak pochenge
    // and ek baar exclude karke
    static boolean helper( int[] nums  , int index, int target){

        if( target==0){
            return true;
        }

        if( target<0|| index>nums.length-1){
            return false;
        }

        boolean includeKaAns= helper(nums, index+1, target-nums[index]);
        boolean excludeKaAns= helper(nums, index+1, target);

        return includeKaAns||excludeKaAns;
    }
}
