class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        Arrays.fill(dp, -1);
        return Math.min(climb(0, cost, dp), climb(1, cost, dp));
    }
    public int climb(int i, int[] cost, int[] dp){
        if(i>=cost.length) return 0;
        if(dp[i] != -1) return dp[i];
        int pick = climb(i+2, cost, dp);
        int skip = climb(i+1, cost, dp);
        return dp[i] = cost[i] + Math.min(pick, skip);
    }
}