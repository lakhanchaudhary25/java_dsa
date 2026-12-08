package LeetcodeProblems;

import java.util.HashSet;

public class LongestConsecutiveSequence {

    //Given an unsorted array of integers nums,
    // return the length of the longest consecutive elements sequence.
    //Input: nums = [100,4,200,1,3,2]
    //Output: 4
    //Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
   static int longestSequence(int[] nums) {
       HashSet<Integer> set = new HashSet<>();
       int count = 0;
       int length = 0;

       for (int num : nums){
           set.add(num);
       }

       for(int num : set){
           if(!set.contains(num-1)){

               int current=num;
               count=1;

               while(set.contains(current+1)){
                   current++;
                   count++;
               }
               length=Math.max(length,count);
           }
       }

     return length;
   }

    static void main(String[] args) {
        int[] nums ={ 0,3,7,2,5,8,4,6,0,1};
        System.out.println(longestSequence(nums));
    }
}
