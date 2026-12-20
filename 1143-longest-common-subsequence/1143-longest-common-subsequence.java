class Solution {
    public int solve(String x, String y, int l1, int l2, int[][] dp) {

        if (l1 == 0 || l2 == 0) {
            return 0;
        }
        if (dp[l1][l2] != -1) {
            return dp[l1][l2];
        }
        if (x.charAt(l1 - 1) == y.charAt(l2 - 1)) {
            return dp[l1][l2]= 1 + solve(x, y, l1 - 1, l2 - 1, dp);
        } else {
            int c1 = solve(x, y, l1, l2 - 1, dp);
            int c2 = solve(x, y, l1 - 1, l2, dp);
            int c = Math.max(c1, c2);
            dp[l1][l2] = c;
            return c;
        }

    }

    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length() + 1][text2.length() + 1];
       
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int ans = solve(text1, text2, text1.length(), text2.length(), dp);
        return ans;
    }
}