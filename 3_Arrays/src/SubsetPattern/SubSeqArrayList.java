package SubsetPattern;

import java.util.ArrayList;
import java.util.Arrays;

public class SubSeqArrayList {


    static void main() {
        ArrayList<String> arr= new ArrayList<>();
        arr=subSeq(" ", "abc",arr);
        System.out.println(arr);
        }


    static ArrayList<String> subSeq(String p, String up, ArrayList<String> arr){

        if(up.isEmpty()){
            arr.add(p);
             return arr;
        }
        char ch = up.charAt(0);

        subSeq(p+ch,up.substring(1),arr);
        subSeq(p,up.substring(1),arr);

        return arr;
    }

    static ArrayList<String> subSeq2(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> arr = new ArrayList<>();
            arr.add(p);
            return arr;
        }
        char ch = up.charAt(0);

       ArrayList<String> left = subSeq2(p+ch,up.substring(1));
        ArrayList<String> right=  subSeq2(p,up.substring(1));
        left.addAll(right);
        return left;
    }

}
