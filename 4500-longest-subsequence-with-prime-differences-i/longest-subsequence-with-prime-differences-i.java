class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int dp[][]=new int[nums.length][nums.length];
        for(int d[]:dp) Arrays.fill(d,-1);
        return helper(nums,-1,0,dp);
    }
    int helper(int nums[],int pre,int i,int dp[][]){
        if(i>=nums.length) return 0;
        int pick=0;
        if(dp[pre+1][i]!=-1) return dp[pre+1][i];
        if(pre==-1 || isPrime(i-pre)){
            pick=1+helper(nums,i,i+1,dp);
        }
        int np=helper(nums,pre,i+1,dp);
        return dp[pre+1][i]=Math.max(pick, np);
    }
    boolean isPrime(int n){
        if(n==1) return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0) return false;

        }
        return true;
    }
}