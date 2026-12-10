class Solution {
    int mod=1000000007;
    public int checkRecord(int n) {
        int dp[][][]=new int[n+1][2][3];
        for(int a[][]:dp){
            for(int b[]:a) Arrays.fill(b,-1);
        }
        return (int)helper(n,0,0,dp);
    }
    long helper(int n,int abs, int late,int dp[][][]){
        if(abs>=2 || late>=3) return 0;

        if(n==0) return 1;
        if(dp[n][abs][late]!=-1) return dp[n][abs][late];
        long count=0;
        count=(count+helper(n-1,abs,0,dp))%mod;
        count=(count+helper(n-1,abs,late+1,dp))%mod;
        count=(count+helper(n-1,abs+1, 0,dp))%mod;
        return dp[n][abs][late]=(int)count%mod;
    }
}