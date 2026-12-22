class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans=0;
       
        HashMap<Character,Integer>map=new HashMap<>();
        for(char c:word.toCharArray()) map.put(c,map.getOrDefault(c,0)+1);
        for(int i=0;i<limits.length;i++){
            char c=chars.charAt(i);
            ans+=Math.min(map.getOrDefault(c,0),limits[i]);
        }
        return ans;
    }
}