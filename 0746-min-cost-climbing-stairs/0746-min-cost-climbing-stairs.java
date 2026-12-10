class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int prev2 = cost[0];
        int prev1 = cost[1];

        for(int i = 2 ; i<=n ; i++) {
            int curr = (i < n ? cost[i] : 0) + Math.min(prev1 , prev2);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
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