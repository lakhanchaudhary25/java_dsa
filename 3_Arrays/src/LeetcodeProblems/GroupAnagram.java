package LeetcodeProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagram {

    static List<List<String>> groupAnagram(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            // create list if not present
            map.putIfAbsent(key, new ArrayList<>());

            // add original word
            map.get(key).add(word);
        }

        // return all grouped values
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] arr = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(groupAnagram(arr));
    }
}


