class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int dp[] = new int[n+1];

        dp[0] = cost[0];
        dp[1] = cost[1];

        for(int i = 2 ; i<=n ; i++) {
            dp[i] = (i < n ? cost[i] : 0) + Math.min(dp[i-1] , dp[i-2]);
        }

        return dp[n];
    }

    public static int memoize(int dp[] , int cost[] , int i) {
        if(i>=cost.length) {
            return 0;   
        }

        if(dp[i] != -1) return dp[i];

        dp[i] = cost[i] + Math.min(memoize(dp , cost , i+1) , memoize(dp , cost , i+2));

        return dp[i];
    }

}