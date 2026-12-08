package LeetcodeProblems;
//Given an array of integers nums, calculate the pivot index of this array.
    //
    //The pivot index is the index where the sum of all the numbers strictly to the left of the index is equal to the sum of all the numbers strictly to the index's right.
    //
    //If the index is on the left edge of the array, then the left sum is 0 because there are no elements to the left. This also applies to the right edge of the array.
    //
    //Return the leftmost pivot index. If no such index exists, return -1

 public class PivotIndex {
     static int pivotIndex(int[]arr){
         int totalSum=0;

         for(int num:arr){
             totalSum+=num;
         }
         int leftSum=0;

         for(int right=0; right<arr.length;right++){
             int rightSum= totalSum- leftSum-arr[right];

             if(leftSum==rightSum){
                 return right;

             }

             leftSum+=arr[right];
         }
         return -1;
     }

     public static void main(String[] args){
         int[] nums = {1,7,3,6,5,6};
         int[] nums2 = {1,2,3};
         int[] nums3 = {1,2,-1};

         System.out.println(pivotIndex(nums));
         System.out.println(pivotIndex(nums2));
         System.out.println(pivotIndex(nums3));


     }
}
