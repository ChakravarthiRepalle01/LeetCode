class Solution {
    int totalCnt = 0;
    public int change(int amount, int[] coins) {
        int n = coins.length;

        //Space Optimization

        int dp[] = new int[amount + 1];

        for(int a = coins[0] ; a <= amount ; a += coins[0]) {
            dp[a]++;
        }
        
        dp[0]++;

        for(int idx = 1 ; idx < n ; idx++) {
            int cur[] = new int[amount + 1];
            cur[0]++;
            for(int a = 0 ; a <= amount ; a++) {
                int notPick = dp[a];
                int pick  = 0;

                if(a >= coins[idx]) pick = cur[a - coins[idx]];

                cur[a] = (pick + notPick);
            }
            dp = cur;
        }

        return dp[amount];

        //Tabulation

        // int dp[][] = new int[n][amount + 1];

        // for(int a = coins[0] ; a <= amount ; a += coins[0]) {
        //     dp[0][a]++;
        // }

        // for(int i = 0 ; i<n ; i++) dp[i][0]++;

        // for(int idx = 1 ; idx < n ; idx++) {
        //     for(int a = 0 ; a <= amount ; a++) {
        //         int notPick = dp[idx - 1][a];
        //         int pick  = 0;

        //         if(a >= coins[idx]) pick = dp[idx][a - coins[idx]];

        //         dp[idx][a] = (pick + notPick);
        //     }
        // }

        // return dp[n-1][amount];

        //Memoization
        // int dp[][] = new int[n][amount + 1];

        // for(int d[] : dp) Arrays.fill(d , -1);

        // dp[n-1][amount] = memoize(amount , coins , dp , n-1);

        // return dp[n-1][amount];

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