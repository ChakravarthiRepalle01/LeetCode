class Solution {
    int totalCnt = 0;
    public int change(int amount, int[] coins) {
        int n = coins.length;

        //Memoization

        int dp[][] = new int[n][amount + 1];

        for(int d[] : dp) Arrays.fill(d , -1);

        dp[n-1][amount] = memoize(amount , coins , dp , n-1);

        return dp[n-1][amount];

        //Brute Force
        // findAllWays(amount , coins , n-1);
        // return totalCnt;
    }

    public int memoize(int amount , int coins[] , int dp[][] , int idx) {
        if(idx < 0) {
            if(amount == 0) return 1;
            return 0;
        }

        if(dp[idx][amount] != -1) return dp[idx][amount];

        //Not Pick
        int notPick = memoize(amount , coins , dp , idx - 1);
        //Pick
        int pick = 0;
        if(amount >= coins[idx]) pick = memoize(amount - coins[idx] , coins , dp , idx);

        dp[idx][amount] = pick + notPick;

        return dp[idx][amount];
    }

    public void findAllWays(int amount , int coins[] , int idx) {
        if(idx < 0) {
            if(amount == 0) totalCnt++;
            return;
        }

        //Not Pick
        findAllWays(amount , coins , idx-1);
        //Pick
        if(amount >= coins[idx]) findAllWays(amount - coins[idx] , coins , idx);
    }

}