class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return fun(nums, nums.length-1, dp);
    }
    int fun(int[] nums, int n, int[] dp){
        if(n == 0){
            return nums[0];
        }
        if(n == 1){
            return Math.max(nums[0], nums[1]);
        }
        if(dp[n] != -1){
            return dp[n];
        }
        int notTake = 0 + fun(nums, n-1, dp);
        int take = 0;
        if(n >= 2){
            take = nums[n] + fun(nums, n-2, dp);
        }
        return dp[n] = Math.max(notTake, take);
    }
}