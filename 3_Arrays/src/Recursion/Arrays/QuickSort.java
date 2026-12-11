package Recursion.Arrays;

import java.util.Arrays;

public class QuickSort {
    static void main() {
        int[] arr ={4,2,5,1,6};
        sort(arr,0,arr.length-1);

        System.out.println(Arrays.toString(arr));

    }
    public static void sort(int[] arr , int low , int high ){

        if(low>high){
            return ;

        }

        int s=low;
        int e=high;
        int m = s+(e-s)/2;
        int pivot = arr[m];

        while(s<=e){
            while(arr[s]<pivot){
                s++;
            }

            while(arr[e]>pivot){
                e--;
            }

            if(s<=e){
                int temp = arr[s];
                arr[s]=arr[e];
                arr[e]=temp;
                s++;
                e--;
            }


        }

        sort(arr,low,e);
        sort(arr,s,high);


    }
}
