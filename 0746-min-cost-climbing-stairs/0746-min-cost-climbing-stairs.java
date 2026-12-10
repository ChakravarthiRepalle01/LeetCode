class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int dp[] = new int[n];

        Arrays.fill(dp , -1);

        memoize(dp , cost , 0);

        return Math.min(memoize(dp , cost , 0) , memoize(dp , cost , 1));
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