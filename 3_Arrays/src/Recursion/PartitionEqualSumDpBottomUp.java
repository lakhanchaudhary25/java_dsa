package Recursion;

public class PartitionEqualSumDpBottomUp {

    // now heres the bottom up approach , instead of going from big target to zero we
    //we start at the bottom with 0 and fills the table will all possible cases till we get to the top ;
    //its just one basic case still need hell lot of practice to get good at dp
    static void main() {
        int[] nums = { 1,5,11,5};
        System.out.println(set(nums));
    }
    static boolean set(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;
        boolean[][] dp = new boolean[nums.length + 1][target + 1];

        dp[0][0] = true;

        for (int i = 1; i <= nums.length; i++) {
            int current = nums[i - 1];

            for (int s = 0; s <= target; s++) {
                // Exclude the current number.
                dp[i][s] = dp[i - 1][s];

                // Include the current number, if it fits.
                if (s >= current) {
                    dp[i][s] = dp[i][s] || dp[i - 1][s - current];
                }
            }
        }

        return dp[nums.length][target];
    }
}

