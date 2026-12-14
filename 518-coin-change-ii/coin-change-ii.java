class Solution {
    public int change(int amount, int[] coins) {
        int dp[][]=new int[coins.length][amount+1];
        for(int d[]:dp) Arrays.fill(d,-1);
        return helper(amount, coins,0,dp);
    }
    int helper(int amount, int coins[], int i,int dp[][]){
        if(i>=coins.length || amount<0) return 0;
        if(amount==0) return 1;
        if(dp[i][amount]!=-1) return dp[i][amount];
        int ans=0;
        for(int j=i;j<coins.length;j++){
            if(amount-coins[j]>=0){
                ans+=helper(amount-coins[j],coins,j,dp);
            }
        }
        return dp[i][amount]=ans;
    }
}