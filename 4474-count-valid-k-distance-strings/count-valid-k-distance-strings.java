class Solution {
    public int countValidStrings(int n, int k) {
        long mod=1000000007;
        long ans=1;
        while(k>0){
            ans=ans*26;
            ans=ans%mod;
            n--;
            k--;
        }
        while(n>0){
            ans*=25;
            ans=ans%mod;
            n--;
        }
        return (int)ans;
    }
}