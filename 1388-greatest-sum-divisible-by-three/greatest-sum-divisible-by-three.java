class Solution {
    public int maxSumDivThree(int[] nums) {
        int[][] dp = new int[nums.length][3];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(nums, 0, 0, dp);
    }

    int helper(int[] nums, int i, int rem, int[][] dp) {

        if (i == nums.length) {
            return rem == 0 ? 0 : -1000000000;
        }

        if (dp[i][rem] != -1) {
            return dp[i][rem];
        }

        int pick = nums[i] + helper(
            nums,
            i + 1,
            (rem - nums[i] % 3 + 3) % 3,
            dp
        );

        int np = helper(nums, i + 1, rem, dp);

        return dp[i][rem] = Math.max(pick, np);
    }
}