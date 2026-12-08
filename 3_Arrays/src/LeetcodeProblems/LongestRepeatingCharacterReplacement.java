package LeetcodeProblems;

//You are given a string s and an integer k.
// You can choose any character of the string and change it to any other uppercase English character.
// You can perform this operation at most k times.
//Return the length of the longest substring containing the same letter you can get after
// performing the above operations.
public class LongestRepeatingCharacterReplacement {
    static int LongestSubstring(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxLength = 0;
        int maxFreq = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            freq[ch-'A']++;

            maxFreq=Math.max(maxFreq,freq[ch-'A']);

            while((right-left+1)-maxFreq>k ){
                char leftChar = s.charAt(left);

                freq[leftChar-'A']--;
                left++;

            }

            maxLength= Math.max(maxLength,right-left+1);

        }

        return maxLength;
    }


       public static void  main(String[] args) {
          String s = "ABAB";
         int  k = 2;
           System.out.println(LongestSubstring(s,k));
    }
}
