package Recursion.Arrays;

import java.util.Arrays;

public class SelectionSort {
    //spilt the array into two and then place smallest to the start
    public static void selectionSort(int[] arr, int index) {
        // Base case: only one element left, already sorted
        if (index >= arr.length - 1) {
            return;
        }

        // Find the minimum in the unsorted part (index to end)
        int minIndex = index;
        for (int i = index + 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }

        // Swap min to the front of the unsorted part
        if (minIndex != index) {
            int temp = arr[index];
            arr[index] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Recurse on the next position
        selectionSort(arr, index + 1);
    }

    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};
        selectionSort(arr, 0);
        System.out.println(java.util.Arrays.toString(arr));
        // Output: [11, 12, 22, 25, 64]
    }
    }

