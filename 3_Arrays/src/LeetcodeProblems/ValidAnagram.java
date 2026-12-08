package LeetcodeProblems;

public class ValidAnagram {
// check for valid Anagram
    static boolean isAnagram(String s, String t) {
        int[] freq= new int[26];
        String a= s.toUpperCase();
        String b=t.toUpperCase();
        int n=t.length();
        for(int i=0; i<s.length();i++){
            char ch = a.charAt(i);
            freq[ch-'A']++;
        }

        for(int j=0 ; j<n;j++){
            char ph= b.charAt(j);

            if(freq[ph-'A']>0){

                freq[ph-'A']--;
            }
            else{
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){

        String s= "anagram";
        String t="nagaram";


        System.out.println(isAnagram(s,t));
    }
}
