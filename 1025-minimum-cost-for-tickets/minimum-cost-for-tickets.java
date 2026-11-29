class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int dp[][]=new int[days.length][400];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        return helper(days,0,costs,0,dp);
    }
    int helper(int days[],int i,int costs[],int daysCovered,int dp[][]){
        if(i>=days.length) return 0;
        if(dp[i][daysCovered]!=-1) return dp[i][daysCovered];
        if(days[i]<=daysCovered) return dp[i][daysCovered]=helper(days,i+1,costs,daysCovered,dp);
        int one_day=0;
        int seven_day=0;
        int thirty_day=0;
        int current_day=days[i];
        if(current_day>daysCovered){
             one_day=costs[0]+helper(days,i+1,costs,current_day+0,dp);
             seven_day=costs[1]+helper(days,i+1,costs,current_day+6,dp);
             thirty_day=costs[2]+helper(days,i+1,costs,current_day+29,dp);
            return Math.min(one_day,Math.min(seven_day,thirty_day));
        }
        return dp[i][daysCovered]=Math.min(one_day,Math.min(seven_day,thirty_day));
    }
}