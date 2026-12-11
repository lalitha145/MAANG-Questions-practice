import java.util.Arrays;

class Solution {
    public int minTaps(int n, int[] ranges) {

        int[][] range = new int[n + 1][2];

        for (int i = 0; i < ranges.length; i++) {
            range[i][0] = i - ranges[i];
            range[i][1] = i + ranges[i];
        }

        // Sort by starting position
        Arrays.sort(range, (a, b) -> Integer.compare(a[0], b[0]));

        int cnt = 0;
        int currentEnd = 0;
        int i = 0;

        while (currentEnd < n) {

            int maxEnd = currentEnd;

            // Find the farthest reachable endpoint
            while (i < range.length && range[i][0] <= currentEnd) {
                maxEnd = Math.max(maxEnd, range[i][1]);
                i++;
            }

            // Cannot extend coverage
            if (maxEnd == currentEnd) {
                return -1;
            }

            currentEnd = maxEnd;
            cnt++;
        }

        return cnt;
    }
}