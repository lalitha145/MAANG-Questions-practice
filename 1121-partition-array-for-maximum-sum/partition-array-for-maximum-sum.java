class Solution {
    public int maxSumAfterPartitioning(int[] nums, int k) {
        int dp[]=new int[nums.length];
        if(nums.length==1 && k==1) return nums[0];
        
    //     // for(int i=arr.length-1;i>=0;i--){
    //     //     int max=0;
    //     //     int ans=0;
    //     //     for(int j=i;j<arr.length && j-i+1<=k;j++){
    //     //          max=Math.max(max,arr[j]);
    //     //          ans=Math.max(ans,(j-i+1)*max+dp[j+1]);
    //     //     }
    //     //     dp[i]=Math.max(dp[i],ans);
           
    //     // }

    //     // return dp[0];
    //     return helper(arr,arr.length-1,k);
    // }
    // // int helper(int arr[],int k,int i,int dp[]){
    // //     if(i>=arr.length) return 0;
    // //     int ans=0;
    // //     if(dp[i]!=0) return dp[i];
    // //     int max=arr[i];
    // //     for(int j=i;j<arr.length && j-i+1<=k;j++){
    // //         int len=j-i+1;
    // //         max=Math.max(max,arr[j]);
    // //         ans=Math.max(ans,len*max+helper(arr,k,j+1,dp));
            
            
          
    // //     }
    // //     return dp[i]=ans;
    // //}

    // int helper(int nums[],int ind,int k){
    //     if(ind<0) return 0;
    //     int ans=0;
    //     int max=0;
    //     for(int j=ind;ind-j+1<=k && j>=0 ;j--){
    //         max=Math.max(max,nums[j]);
    //         int len=ind-j+1;
    //         ans=Math.max(ans,max*len+helper(nums,j-1,k));

    //     }
    //     return ans;
    // }
    dp[0]=nums[0];
    for(int i=1;i<nums.length;i++){
        int ans=0;
        int max=0;
        for(int j=i;i-j+1<=k && j>=0;j--){
            max=Math.max(max,nums[j]);
            int len=i-j+1;
            int pre=j-1>=0?dp[j-1]:0;
            ans=Math.max(ans,max*len+pre);
        }
        dp[i]=ans;
    }
    return dp[nums.length-1];
    }
}