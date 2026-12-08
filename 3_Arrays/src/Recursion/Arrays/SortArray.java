package Recursion.Arrays;

public class SortArray
{

    static void main() {
        int[] arr = {1,2,1,4,5};

        System.out.println(sort(arr));
    }
    public static boolean sort(int[] arr){
        return helper(arr, 0);
    }
    public static boolean helper(int[] arr , int n){

        if(n==arr.length-1){
            return true;
        }
        if(arr[n]>arr[n+1]){
            return false;
        }
        return helper(arr,++n);

    }

}
