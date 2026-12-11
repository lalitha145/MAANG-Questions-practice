class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n=startTime.length;
        int jobs[][]=new int[n][3];
        int dp[]=new int[n];
        for(int i=0;i<n;i++){
            jobs[i][0]=startTime[i];
            jobs[i][1]=endTime[i];
            jobs[i][2]=profit[i];
        }
        Arrays.sort(jobs,(a,b)->a[0]-b[0]);
        return helper(jobs,0,dp);
    }
    int helper(int jobs[][],int i,int dp[]){
        if(i>=jobs.length) return 0;
        if(dp[i]!=0) return dp[i];
        int np=helper(jobs,i+1,dp);
        int nextIndex=findNextPossibleIndex(jobs,i);
        int pick=jobs[i][2]+helper(jobs,nextIndex,dp);
        
        return dp[i]=Math.max(pick, np);
    }
    int findNextPossibleIndex(int jobs[][], int i){
        int val=jobs[i][1];
        int low=i;
        int high=jobs.length-1;
      //  int ans=0;
        while(low<=high){
            int mid=(low+high)/2;
            if(jobs[mid][0]>=val){
                high=mid-1;
               
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}