class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int dp[]=new int[arr.length];
        Arrays.fill(dp,-1);
        return helper(arr, k,0,dp);
    }
    int helper(int nums[], int k, int i,int dp[]){
        if(i>=nums.length)return 0;
        if(dp[i]!=-1) return dp[i];
        int max=0;
        int ans=0;
        for(int j=i;j<i+k && j<nums.length;j++){
            max=Math.max(max,nums[j]);
            ans=Math.max(ans,max*(j-i+1)+helper(nums,k,j+1,dp));
        }
        return dp[i]=ans;
    }
}