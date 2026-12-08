package LeetcodeProblems;

public class KadaneAlgo {

    static int maxSubArray(int[] nums){

        int sum =0;
        int maxSum=Integer.MIN_VALUE;

        for(int num:nums){
            sum+=num;

            maxSum=Math.max(maxSum,sum);

            if(sum<0){
                sum=0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args){
        int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
        int[] arr1= {5,4,-1,7,8};
        int[] arr2 = {1};

        System.out.println(maxSubArray(arr));
        System.out.println(maxSubArray(arr1));
        System.out.println(maxSubArray(arr2));
    }
}
