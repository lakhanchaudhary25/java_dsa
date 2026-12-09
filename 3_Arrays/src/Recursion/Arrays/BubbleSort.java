package Recursion.Arrays;

import java.util.Arrays;

public class BubbleSort {
// the main idea is to take the largest to the end O(n2)
    public static void sort(int[] arr, int n){
        if(n==1) return ;

        for(int i = 0 ; i<n-1;i++){
            if(arr[i]>arr[i+1]){
                int temp = arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }

        }

        sort(arr,n-1);

    }

    static void main() {
        int[]arr= {4,4,3,2,1};
        sort(arr,arr.length);
        System.out.println(Arrays.toString(arr));

    }
}
