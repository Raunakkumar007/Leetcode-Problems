class Solution {
    public int uniquePaths(int m, int n) {
        int i = 1, j = 1;
        int[][] dp = new int[m][n];
        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
        return fxn(m, n, i, j, dp);
    }
    int fxn(int m, int n, int i, int j, int[][] dp){
        if(m == 1 || n == 1){
            return 1;
        }
        if(i == m || j == n){
            return 1;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        return dp[i][j] = fxn(m, n, i+1,j, dp) + fxn(m, n, i, j+1, dp);

    }
}