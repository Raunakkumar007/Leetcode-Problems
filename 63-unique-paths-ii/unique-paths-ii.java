class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length-1;
        int n = obstacleGrid[0].length-1;
        int[][] dp = new int[m+1][n+1];
        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
        return fxn(obstacleGrid, m, n, 0, 0, dp);
    }
    int fxn(int[][] grid, int m, int n, int i, int j, int[][] dp){
        if(i > m || j > n){
            return 0;
        }
        if(grid[i][j] == 1){
            return 0;
        }
        if(i == m && j == n){
            return 1;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        return dp[i][j] = fxn(grid, m, n, i+1, j, dp) + fxn(grid, m, n, i, j+1, dp);
    }
}