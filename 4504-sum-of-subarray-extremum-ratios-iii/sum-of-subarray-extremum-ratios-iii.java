class Solution {
    public long extremumRatioSum(int[] nums) {
        if(nums.length==1) return 1;
        long ans=nums.length;
        long cnt=1;
        for(int  i=0;i<nums.length;){
            if( i+1<nums.length && nums[i]==nums[i+1]){
            while(i+1<nums.length && nums[i]==nums[i+1]){
                cnt++;
                i++;
            }
            ans+=(cnt*(cnt-1))/2;
            } else{
               i++;
               cnt=1;
              // ans+=cnt;
            }
            
        }
        return ans;
    }
}