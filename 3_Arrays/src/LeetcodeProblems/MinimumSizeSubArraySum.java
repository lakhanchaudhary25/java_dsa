package LeetcodeProblems;

//Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.
public class MinimumSizeSubArraySum {

    static int minimumSizeSubarray(int[] nums, int target){
        int sum=0;
        int left=0;
        int minLength=Integer.MAX_VALUE;
        for(int right=0; right<nums.length;right++){
            sum+=nums[right];
            while(sum>=target){
                minLength=Math.min(minLength,right-left+1);
                sum-=nums[left];
                left++;
            }

        }
        if(minLength==Integer.MAX_VALUE){
            return 0;
        }
        return minLength;
    }

    static void main(String[] args) {

        int[] num= {2,3,1,2,4,3};
        int k= 7;
        int[] num1 = {1,1,1,1,1,1,1,1};
        int k1= 11;

        System.out.println(minimumSizeSubarray(num,k));
        System.out.println(minimumSizeSubarray(num1,k1));

    }
}
