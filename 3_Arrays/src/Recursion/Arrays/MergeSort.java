package Recursion.Arrays;
import java.util.Arrays;

public class MergeSort {

    public static int[] sort(int[] arr){
        int n = arr.length;
        if(n==1) return arr;

        int mid = n/2;

        int[] left = sort(Arrays.copyOfRange(arr,0,mid));
        int[] right = sort(Arrays.copyOfRange(arr,mid,n));

        return merge(left,right);
    }

    public static int[] merge(int[] first, int[] second){

        int[] mix = new int[first.length+second.length];
        int i=0;
        int j =0;
        int k=0;

        while(i< first.length&&j< second.length){

            if(first[i]<second[j]){
                mix[k]=first[i];
                i++;
            }
            else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }

        while(j< second.length){
            mix[k]=second[j];
            j++;
            k++;
        }

        while(i<first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }

        return mix;
    }

    static void main() {

        int[] arr={2,4,5,6,2,6,9,1};

        arr=sort(arr);

        System.out.println(Arrays.toString(arr));




    }
}
