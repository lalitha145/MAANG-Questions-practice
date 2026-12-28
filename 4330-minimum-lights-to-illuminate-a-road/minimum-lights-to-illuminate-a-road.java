class Solution {
    public int minLights(int[] lights) {
       int b[]=new int[lights.length+1];
       int ans=0;
       for(int i=0;i<lights.length;i++){
        if(lights[i]==0) continue;
        int low=Math.max(0,i-lights[i]);
        int high=Math.min(lights.length-1,i+lights[i]);
       // System.out.println(low+"  "+high);
        b[low]+=1;
        b[high+1]=b[high+1]-1;


       }
    //   System.out.println("Before "+Arrays.toString(b));
       
       for(int i=1;i<b.length;i++){
        b[i]+=b[i-1];
       }
       boolean fZ=false;
       for(int i=0;i<b.length-2;i++){
        if(b[i]==0 && b[i+1]==0){
           
         
            ans++;
            i+=2;
            if(i>=b.length-2) {
                fZ=true;
               // System.out.println("hi");
            }
        }
        else if(b[i]==0) ans++;
       }
       if(fZ==false  && b[b.length-2]==0) ans++;
    //  System.out.println(Arrays.toString(b));
       return ans;

    }
}