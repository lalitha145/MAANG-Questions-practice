class Solution {
    public int change(int amount, int[] coins) {
        int dp[][]=new int[coins.length+1][amount+1];
    //     for(int d[]:dp) Arrays.fill(d,-1);
    //     return helper(amount, coins,0,dp);
    // }
    // int helper(int amount, int coins[], int i,int dp[][]){
    //     if(i>=coins.length || amount<0) return 0;
    //     if(amount==0) return 1;
    //     if(dp[i][amount]!=-1) return dp[i][amount];
    //     int ans=0;
    //     for(int j=i;j<coins.length;j++){
    //         if(amount-coins[j]>=0){
    //             ans+=helper(amount-coins[j],coins,j,dp);
    //         }
    //     }
    //     return dp[i][amount]=ans;

       for(int i=0;i<coins.length;i++){
        dp[i][0]=1;
       }
        for(int i=coins.length-1;i>=0;i--){
         
            
            for(int a=1;a<=amount;a++){
                int ans=0;
                if(a-coins[i]>=0){
                    ans+=dp[i][a-coins[i]];

                }
                ans+=dp[i+1][a];
                dp[i][a]=ans;
            }
           
        }
        return dp[0][amount];
   }
}