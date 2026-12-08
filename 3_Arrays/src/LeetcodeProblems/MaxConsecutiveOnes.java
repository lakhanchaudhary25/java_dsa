package LeetcodeProblems;

public class MaxConsecutiveOnes {
    //Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.

    static int maxOnes(int[] arr, int k){
        int left=0;
        int count=0;
        int maxLength=0;

        for(int right=0; right<arr.length; right++){
            if(arr[right]==0){
                count++;

            }

            while(count>k){
                if(arr[left]==0){
                    count--;
                }
                left++;
            }

            maxLength=Math.max(maxLength,right-left+1);

        }

        return maxLength;


    }

    public static void main(String[] args){

        int[] arr = {1,1,1,0,0,0,1,1,1,1,0};
        int k =2;

        int[] arr2= {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k2= 3;

        int[] arr3= {0,1,0,1,0,1,0,1,0,1,0,1};

        int k3= 4;

        System.out.println(maxOnes(arr,k));
        System.out.println(maxOnes(arr2,k2));
        System.out.println(maxOnes(arr3,k3));
    }

}
