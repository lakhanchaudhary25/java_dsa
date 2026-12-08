package LeetcodeProblems;
//You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array fruits where fruits[i] is the type of fruit the ith tree produces.
//
//You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:
//
//You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on the amount of fruit each basket can hold.
//Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
//Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
//Given the integer array fruits, return the maximum number of fruits you can pick.

// now in this problem instead of getting confused with the rules of the fruits and the baskets we are gonna do this with the sliding window approach
//so for our validation condition we will be using hashmap method : map.size()>2

import java.util.HashMap;
import java.util.Map;

public class FruitInTheBasket {
    static int totalFruits(int[] fruits) {
        int left = 0;
        int maxLength= 0;
        int n = fruits.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int right =0; right<n;right++) {

            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);
            //validation condition: only 2 distinct fruits allowed at a time in map
            while (map.size() > 2) {

                map.put(fruits[left], map.getOrDefault(fruits[left], 0) - 1);

                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }
                left++;

            }
            maxLength = Math.max(maxLength, right - left + 1);

        }

        return maxLength;

    }

    static void main(String[] args) {
        int[] fruits = { 1,2,1};
        int[]  fruits1= { 1,2,3,2,2};

        System.out.println(totalFruits(fruits));
        System.out.println(totalFruits(fruits1));
    }
}