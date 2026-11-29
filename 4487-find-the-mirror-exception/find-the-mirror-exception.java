class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int ele:nums) set.add(ele);
        for(int ele:nums){
            int reverse=reverse(ele);
            if(!set.contains(reverse)) return ele;
        }
        return -1;
    }
    int reverse(int n){
        int sum=0;
        int mul=1;
        int rev=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n/=10;
        }
        return rev;


    }
    //sum=sum10+rem;
}