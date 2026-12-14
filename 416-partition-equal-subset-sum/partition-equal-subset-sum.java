class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;

        for (int ele : nums) sum += ele;

        if (sum % 2 != 0) return false;

        int target = sum / 2;

        boolean[][] dp = new boolean[target + 1][nums.length+1];

    //     return helper(target, nums, 0, dp);
    // }

    // boolean helper(int sum, int[] nums, int i, Boolean[][] dp) {
    //     if (sum == 0) return true;

    //     if (i >= nums.length || sum < 0) return false;

    //     if (dp[sum][i] != null) return dp[sum][i];

    //     boolean np = helper(sum, nums, i + 1, dp);

    //     boolean pick = helper(sum - nums[i], nums, i + 1, dp);

    //     return dp[sum][i] = pick || np;
    // }
    for (int i = 0; i <= nums.length; i++) {
    dp[0][i] = true;
   }


    for(int t=0;t<=target;t++){
        for(int i=nums.length-1;i>=0;i--){
        boolean pick=false;
        
        if(t-nums[i]>=0){
            pick=dp[t-nums[i]][i+1];

        }
        boolean np=dp[t][i+1];
        dp[t][i]=pick || np;

    }
    }
    return dp[target][0];
}
}
