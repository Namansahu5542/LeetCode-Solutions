class Solution {

    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        return dfs(grid, 0, 0, dp);
    }

    private int dfs(int[][] grid, int i, int j, int[][] dp) {

        int m = grid.length;
        int n = grid[0].length;

      
        if (i >= m || j >= n) {
            return Integer.MAX_VALUE;
        }

        if (i == m - 1 && j == n - 1) {
            return grid[i][j];
        }

       
        if (dp[i][j] != 0) {
            return dp[i][j];
        }

      
        int down = dfs(grid, i + 1, j, dp);

        int right = dfs(grid, i, j + 1, dp);

        
        dp[i][j] = grid[i][j] + Math.min(down, right);

        return dp[i][j];
    }
}