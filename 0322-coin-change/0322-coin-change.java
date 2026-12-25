class Solution {
    int minCoins = Integer.MAX_VALUE;
    int INF = (int)1e9;
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;

        //Space Optimization
        int dp[] = new int[amount + 1];

        for(int idx = 0 ; idx < n ; idx++) {
            int cur[] = new int[amount + 1];
            for(int money = 1 ; money <= amount ; money++) {
                int case1 , case2;
                case1 = case2 = INF;

                if(idx > 0) case1 = dp[money];

                if(coins[idx] <= money) {
                    case2 = 1 + cur[money-coins[idx]];
                }

                cur[money] = Math.min(case1 , case2);
            }
            dp = cur;
        }

        return dp[amount] >= INF ? -1 : dp[amount];

        //Tabulation
        // int dp[][] = new int[n][amount+1];

        // for(int idx = 0 ; idx<n ; idx++) {
        //     for(int money = 1 ; money <= amount ; money++) {
        //         int case1 , case2;
        //         case1 = case2 = INF;

        //         if(idx > 0) case1 = dp[idx-1][money];

        //         if(coins[idx] <= money) {
        //             case2 = 1 + dp[idx][money - coins[idx]];
        //         }

        //         dp[idx][money] = Math.min(case1 , case2);
        //     }
        // }

        // return dp[n-1][amount] >= INF ? -1 : dp[n-1][amount];

        //Memoize
        //represents upto idx i no of coins needed to get amount j
        // int dp[][] = new int[n][amount+1];

        // for(int d[] : dp) Arrays.fill(d , -1);

        // dp[n-1][amount] = memoize(coins , amount , dp , n-1);

        // return dp[n-1][amount] >= INF ? -1 : dp[n-1][amount];

        //Brute Force
        // findAllWays(coins , amount , 0 , n-1);
        // return minCoins == Integer.MAX_VALUE ? -1 : minCoins;
    }

    public int memoize(int coins[] , int amount , int dp[][] , int idx) {

        if(amount == 0) return 0;

        if(idx < 0) return INF;

        if(dp[idx][amount] != -1) return dp[idx][amount];

        int case1 , case2;
        case1 = case2 = INF;

        case1 = memoize(coins , amount , dp , idx - 1);
        
        if(coins[idx] <= amount) {
            case2 = 1 + memoize(coins , amount - coins[idx] , dp , idx);
        }

        dp[idx][amount] = Math.min(case1 , case2);

        return dp[idx][amount];
    }

    public void findAllWays(int coins[] , int amount , int currCoins , int idx) {
        if(idx < 0) {
            if(amount == 0) {
                minCoins = Math.min(minCoins , currCoins);
            }
            return;
        }

        //notPick
        findAllWays(coins , amount , currCoins , idx - 1);
        //Pick
        if(coins[idx] <= amount) {
            //Move
            findAllWays(coins , amount - coins[idx] , currCoins + 1 , idx - 1);
            //Stay
            findAllWays(coins , amount - coins[idx] , currCoins + 1 , idx);
        }
    }

}