class Solution {
    public int stoneGameV(int[] stoneValue) {
        int n=stoneValue.length;
        int pre[]=new int[n];
        int dp[][]=new int[n][n];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        pre[0]=stoneValue[0];
        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+stoneValue[i];
        }
        return helper(pre,stoneValue,0,n-1,dp);

    }
    int helper(int pre[],int stones[], int i, int j,int dp[][]){
        if(i>=j) return 0;
      
        int ans=0;
       // System.out.println(totalSum);
       if(dp[i][j]!=-1) return dp[i][j];
        for(int k=i;k<j;k++){
            int leftSum=pre[k]-(i==0?0:pre[i-1]);
            int rightSum=pre[j]-pre[k];
          //  System.out.println(leftSum+" "+rightSum);
            if(leftSum<rightSum){
                ans=Math.max(ans,leftSum+helper(pre,stones,i,k,dp));

            }else if(leftSum==rightSum){
                ans=Math.max(ans,Math.max(leftSum+helper(pre,stones,i,k,dp),rightSum+helper(pre,stones,k+1,j,dp)));
            }else{
                ans=Math.max(ans,rightSum+helper(pre,stones,k+1,j,dp));
            }
        }
        return dp[i][j]=ans;
    }
    
    
}