package LeetcodeProblems;

import java.util.HashMap;
//Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.

public class SubArraySum {

static int subArray(int[] arr, int k ){
     int count =0;
     int sum =0;

    HashMap<Integer,Integer> map = new HashMap<>();
    map.put(0,1);

    for(int num:arr){

        sum+=num;

        if(map.containsKey(sum-k)){
            count+=map.get(sum-k);
        }

        map.put(sum,map.getOrDefault(sum,0)+1);

    }



    return count;
}

public static void main(String[] args){

    int[] num= {1,2,3,4,5,6,7,8,9,10};

    int k =3;

    System.out.println(subArray(num,k));
}
}
