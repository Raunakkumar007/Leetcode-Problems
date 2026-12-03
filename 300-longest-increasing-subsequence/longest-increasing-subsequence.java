class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length+1];
        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
        return fxn(nums, 0, -1, dp);
    }
    int fxn(int[] nums, int c, int p, int[][] dp){
        if(c == nums.length){
            return 0;
        }
        if(dp[c][p+1] != -1){
            return dp[c][p+1];
        }
        int exc = fxn(nums, c+1, p, dp);
        int inc = 0;
        if(p == -1 || nums[c] > nums[p]){
            inc = 1 + fxn(nums, c+1, c, dp);
        }
        return dp[c][p+1] = Math.max(exc, inc);
    }
}