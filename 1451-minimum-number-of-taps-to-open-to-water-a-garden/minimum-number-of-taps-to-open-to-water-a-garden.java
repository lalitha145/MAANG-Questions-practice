import java.util.Arrays;

class Solution {
    public int minTaps(int n, int[] ranges) {

        int[][] range = new int[n + 1][2];

        for (int i = 0; i < ranges.length; i++) {
            range[i][0] = i - ranges[i];
            range[i][1] = i + ranges[i];
        }

      
        Arrays.sort(range, (a, b) -> Integer.compare(a[0], b[0]));

        int cnt = 0;
        int currentEnd = 0;
        int i = 0;

        while (currentEnd < n) {
            int maxEnd=currentEnd;
            while(i<=n && range[i][0]<=currentEnd){
                maxEnd=Math.max(maxEnd,range[i][1]);
                i++;
            }
            if(maxEnd==currentEnd) return -1;
            cnt++;
            currentEnd=maxEnd;

           
        }

        return cnt;
    }
}