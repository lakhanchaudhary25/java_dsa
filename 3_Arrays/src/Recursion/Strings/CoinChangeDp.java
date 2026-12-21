package Recursion.Strings;

import java.util.Arrays;

public class CoinChangeDp {

    public static void main(String[] args) {
        int[] coins = {411, 412, 413, 414, 415, 416, 417, 418, 419, 420, 421, 422};
        System.out.println(change(coins, 9864)); // Runs instantly: 24
    }

    static int change(int[] coins, int amount) {


        // 1. Create 2D memo: [coins.length][amount + 1]
        int[][] memo = new int[coins.length][amount + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        int ans = helper(coins, amount, 0, memo);
        return ans >= (int) 1e9 ? -1 : ans;
    }

    static int helper(int[] arr, int amount, int index, int[][] memo) {
        if (amount == 0) return 0;
        if (amount < 0 || index >= arr.length) return (int) 1e9;

        // 2. Return cached answer if already solved
        if (memo[index][amount] != -1) {
            return memo[index][amount];
        }

        int include = 1 + helper(arr, amount - arr[index], index, memo);
        int exclude = helper(arr, amount, index + 1, memo);

        // 3. Save answer before returning
        return memo[index][amount] = Math.min(include, exclude);
    }
}
