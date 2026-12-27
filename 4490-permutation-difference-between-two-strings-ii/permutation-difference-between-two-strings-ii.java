class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans=0;
        HashMap<Character,List<Integer>> map1=new HashMap<>();
        HashMap<Character,List<Integer>> map2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map1.computeIfAbsent(s.charAt(i),k->new ArrayList<>()).add(i);
            map2.computeIfAbsent(t.charAt(i),k->new ArrayList<>()).add(i);
        }
        for(char key:map1.keySet()){
            List<Integer> l1=map1.get(key);
            List<Integer> l2=map2.get(key);
            for(int i=0;i<l1.size();i++){
                ans+=(Math.abs(l1.get(i)-l2.get(i)));
            }
        }
        return ans;
    }
}