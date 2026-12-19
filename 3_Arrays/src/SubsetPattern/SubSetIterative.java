package SubsetPattern;

import java.util.ArrayList;
import java.util.List;

public class SubSetIterative {

    static List<List<Integer>> SubSet(int[] arr){

        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n = outer.size();
            for(int i =0 ; i<n ; i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));

                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }

    static void main() {
        List<List<Integer>> outer = new ArrayList<>();
        int[] arr ={ 1,2,3};
        outer = SubSet(arr);
//       for(List list: outer){
        System.out.println(outer);}
}
