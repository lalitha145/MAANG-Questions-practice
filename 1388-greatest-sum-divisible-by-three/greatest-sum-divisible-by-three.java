class Solution {
    public int maxSumDivThree(int[] nums) {
        int dp[][]=new int[nums.length][3];
        
        return helper(nums,0,0,dp);
        
    }
    int helper(int nums[], int i, int rem,int dp[][]){
        
        if(i==nums.length){
            return rem==0?0:(int)-1e9;
        }
        if(dp[i][rem]!=0) return dp[i][rem];
        int pick=nums[i]+helper(nums,i+1,(nums[i]+rem)%3,dp);
        int np=helper(nums,i+1, rem,dp);
       

        return dp[i][rem]=Math.max(pick,np);

    }
}