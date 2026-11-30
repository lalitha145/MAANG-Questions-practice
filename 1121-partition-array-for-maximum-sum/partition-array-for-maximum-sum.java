class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int dp[]=new int[arr.length];

        return helper(arr,k,0,dp);
    }
    int helper(int arr[],int k,int i,int dp[]){
        if(i>=arr.length) return 0;
        int ans=0;
        if(dp[i]!=0) return dp[i];
        int max=arr[i];
        for(int j=i;j<arr.length && j-i+1<=k;j++){
            int len=j-i+1;
            max=Math.max(max,arr[j]);
            ans=Math.max(ans,len*max+helper(arr,k,j+1,dp));
            
            
          
        }
        return dp[i]=ans;
    }
}