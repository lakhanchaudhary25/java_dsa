package Recursion.Arrays;

import java.util.ArrayList;

public class ReturnArrayList {

    public static ArrayList<Integer> search(int[]arr, int target, int index){
        ArrayList<Integer> list = new ArrayList<>();
        if( index == arr.length){
            return list;
        }

        if( arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> ansFromBelow= search(arr, target, ++index);
         list.addAll(ansFromBelow);
         return list;
    }

    static void main() {
        int[] arr = {1,2,3,4,5,6,7,8,2,4,2};
        int target = 2;


        search ( arr, target,0);
        System.out.println(search ( arr, target,0));

    }
}
