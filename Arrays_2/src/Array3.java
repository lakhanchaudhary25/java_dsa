public class Array3 {
    static void segregate0and1(int[] arr) {
        int len = arr.length;
        int l = 0;
        int r = len - 1;
        while (l < r) {
            while (arr[r] == 1) {
                r--;
            }
            while (arr[l] == 0) {
                l++;
            }
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            r--;
            l++;
        }

    }

    static void printArray(int[] arr) {
        for (int a : arr) {
            System.out.println(a + " ");
        }
    }

    static void main() {
        int[] arr = {1, 0, 0, 0, 1, 1, 0};
        segregate0and1(arr);
        printArray(arr);
    }
}
