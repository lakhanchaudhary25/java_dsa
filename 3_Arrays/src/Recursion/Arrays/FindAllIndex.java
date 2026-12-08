package Recursion.Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class FindAllIndex {
      public static ArrayList<Integer> search(int[]arr, int target, int index , ArrayList<Integer> list){
           if( index == arr.length){
               return list;
           }

           if( arr[index]==target){
               list.add(index);
           }

           return search(arr, target, ++index,list);
      }

    static void main() {
        int[] arr = {1,2,3,4,5,6,7,8,2,4,2};
        int target = 2;

        ArrayList<Integer> ans = new ArrayList<>();
                search ( arr, target,0,ans);
        System.out.println(ans);
           ans.stream().forEach(System.out::println);
    }
}
