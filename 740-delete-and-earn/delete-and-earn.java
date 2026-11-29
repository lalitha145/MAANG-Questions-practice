class Solution {
    public int deleteAndEarn(int[] nums) {
       int max=0;
       for(int ele:nums){
        max=Math.max(max,ele);
       }
       int fre[]=new int[max+1];
       for(int i=0;i<nums.length;i++){
          fre[nums[i]]++;
       }
       HashMap<Integer,Integer> memo=new HashMap<>();
       return helper(fre,max,memo);
    }
    int helper(int fre[],int max,HashMap<Integer,Integer>memo){
        if(max==0) return 0;
        if(max==1) return fre[max];
        if(memo.containsKey(max)) return memo.get(max);
        int pick=0;
        int np=helper(fre,max-1,memo);
        pick=max*fre[max]+helper(fre,max-2,memo);
        memo.put(max,Math.max(pick,np));
        return Math.max(pick,np);
    }

}