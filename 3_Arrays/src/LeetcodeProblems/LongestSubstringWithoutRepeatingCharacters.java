package LeetcodeProblems;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {

    //Given a string s, find the length of the longest substring without duplicate characters.

     static int longestSubstring(String s){
         int maxLength=0;
         int left =0;
         Map<Character,Integer> map=new HashMap<>();

         int r;
         for( r=0;r<s.length();r++){
             char ch= s.charAt(r);
             if(map.containsKey(ch)){
                 left= Math.max(left,map.get(ch)+1);

             }
             map.put(ch,r);

             maxLength=Math.max(maxLength,r-left+1);
         }
         return maxLength;
     }


    static void main(String[] args) {
        String s ="abcabcabcabcc";

        System.out.println(longestSubstring(s));
    }
}
