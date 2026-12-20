package Recursion;

public class BinarySearch {
    static void main() {
        int[] arr= {1,2,3,4,5,6};
        System.out.println(search(arr,5));
    }
    static int search(int[] arr, int target){
        return helper(arr,target,0,arr.length-1);
    }
    static int helper(int[] arr, int t, int left, int right){
        if(left>right){
            return -1;
        }
        int mid = left+(right-left)/2;

        if(arr[mid]==t){
            return mid;
        }


        if(t<arr[mid]){
          return  helper(arr,t,left,mid-1);
        }
        else{
           return helper(arr,t,mid+1,right);
        }
    }
}
