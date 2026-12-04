class Solution {
    static int[] dp;
    public int rob(int[] arr) {
       dp = new int[arr.length]; // 0 to n-1
       Arrays.fill(dp, -1);
       return helper(arr, 0);
    }
    public int helper(int[] arr, int i){
        if(i>=arr.length) return 0;
        if(dp[i] != -1) return dp[i]; 
        int pick = arr[i] + helper(arr, i+2);
        int skip = helper(arr, i+1);
        return dp[i] = Math.max(pick, skip);
    }
}