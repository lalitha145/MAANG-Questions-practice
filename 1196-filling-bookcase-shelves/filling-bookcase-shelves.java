class Solution {
    public int minHeightShelves(int[][] books, int shelfWidth) {
        int dp[]=new int[books.length];

        return helper(books, shelfWidth,0,dp);
    }
   int helper(int[][] books, int shelfWidth, int i, int dp[]) {
    if (i == books.length) return 0;
    if(dp[i]!=0) return dp[i];

    int width = 0;
    int maxHeight = 0;
    int ans = Integer.MAX_VALUE;

    for (int j = i; j < books.length; j++) {
        width += books[j][0];

        if (width > shelfWidth) break;

        maxHeight = Math.max(maxHeight, books[j][1]);
        
     //  System.out.println( maxHeight + helper(books, shelfWidth, j + 1));
        ans = Math.min(
            ans,
            maxHeight + helper(books, shelfWidth, j + 1,dp)
        );
        //System.out.println( maxHeight + helper(books, shelfWidth, j + 1,dp));
     
    }

    return dp[i]=ans;
}
}