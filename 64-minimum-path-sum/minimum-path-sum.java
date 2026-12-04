class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length-1;
        int n = grid[0].length-1;
        int[][] dp = new int[m+1][n+1];
        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
        return fxn(grid, m, n, 0, 0, dp);
    }
    int fxn(int[][] grid, int m, int n, int i, int j, int[][] dp){
        if(i > m || j > n){
            return Integer.MAX_VALUE;
        }
        if(i == m && j == n){
            return grid[i][j];
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int down = fxn(grid, m, n, i+1, j, dp);
        int right = fxn(grid, m, n, i, j+1, dp);
        return dp[i][j] = grid[i][j] + Math.min(down, right);
    }
}