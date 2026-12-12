class Solution {
    public int numberOfArrays(String s, int k) {
        int dp[]=new int[s.length()];
        Arrays.fill(dp,-1);
        int mod=1000000007;
        return helper(s,k,0,dp,mod);
    }
    int helper(String s, int k,int i,int dp[],int mod){
      //  if(i==s.length) return 1;
         if(i>=s.length()) return 1;
         if(s.charAt(i)=='0') return 0;
         if(dp[i]!=-1) return dp[i];
         long ans=0;
         for(int j=i;j<s.length() && Long.parseLong(s.substring(i,j+1))<=k;j++){

            String temp=s.substring(i,j+1);
            if(Long.parseLong(temp)<=k && Long.parseLong(temp)>0){
                ans=(ans+helper(s,k,j+1,dp,mod))%mod;
            
            } 
            

         }
         return dp[i]=(int)ans;
    }
}