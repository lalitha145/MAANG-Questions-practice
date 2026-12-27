class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans=0;
        HashMap<Character,Queue<Integer>> map1=new HashMap<>();
     //   HashMap<Character,Queue<Integer>> map2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map1.computeIfAbsent(s.charAt(i),k->new LinkedList<>()).add(i);
           // map2.computeIfAbsent(t.charAt(i),k->new LinkedList<>()).add(i);
        }
        //System.out.println(map1);
       for(int i=0;i<t.length();i++){
          ans+=Math.abs(i-map1.get(t.charAt(i)).poll());
       }
        return ans;
    }
}