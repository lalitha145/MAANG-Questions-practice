class Solution {
    public long countPairs(int[] nums, int d) {
        int digitSum[]=new int[9*9+1];
        long ans=0;
        for(int i=d;i<nums.length;i++){
            int a=findDigitSum(nums[i-d]);
            digitSum[a]++;
            int b=findDigitSum(nums[i]);
            ans+=digitSum[b];
        }
        return ans;
    }
    int findDigitSum(int n){
        int cnt=0;
        while(n>0){
            cnt+=n%10;
            n/=10;
        }
        return cnt;
    }
}