class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int a[]=new int[101];
        List<Integer> ans=new ArrayList<>();
        for(int bulb:bulbs){
            if(a[bulb]==0) {
                a[bulb]=1;
            }else{
                a[bulb]=0;
            }
        }
        for(int i=1;i<=100;i++){
            if(a[i]>=1) ans.add(i);
        }
        return ans;
    }
}