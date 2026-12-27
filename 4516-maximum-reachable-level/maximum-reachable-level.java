class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int ans=x;
        while(t>=0 && ans<=99){
            if(ans<70){
                if(t-fastRate>=0){
                t-=fastRate;
                ans++;
                }else break;
            
        }else if(t-slowRate>=0){
            ans++;
            t-=slowRate;
        }else break;
        }
      //  if(t==0) ans++;
        return ans;

    }
}