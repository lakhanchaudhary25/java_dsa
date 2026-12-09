package Recursion.Arrays;

public class RotatedSortedArray {

    public static int search(int[] arr , int target , int s , int e){

        if(s>=e){
            return -1;
        }
        int mid = s+(e-s)/2;

        if(target==arr[mid]){
            return mid;
        }

        if(arr[s]<=arr[mid]){
            if(target >=arr[s]&&target<=arr[mid]){
                return search(arr,target,s,mid-1);
            }
            else return search(arr, target , mid+1, e);
        }

        if(target<=arr[e]&&target>=arr[mid]){
            return search(arr,target,mid+1,e);
        }
        return search(arr,target,s,mid-1);
    }
}
