package LeetcodeProblems;

import java.util.HashMap;
// we want to find the length of longest substring without repeating characters
public class LongestSubstring {

    static int subString(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        int left =0 ;
        int maxLength=0;

        for(int right=0; right<s.length();right++){
            char ch= s.charAt(right);
            if(map.containsKey(ch)){
                left= Math.max(left,map.get(ch)+1);
            }
            map.put(ch,right);

            maxLength=Math.max(maxLength,right-left+1);
        }
        return maxLength;

    }

    public static void main(String[] args){
        String s ="abcabcbb";
        String s2="bbbbb";
        String s3 = "pwwkew";

        System.out.println(subString(s));
        System.out.println(subString(s2));
        System.out.println(subString(s3));
    }
}
