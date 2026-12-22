class Solution {
    int maxProfit = 0;
    public int maxProfit(int[] prices , int fee) {
        int n = prices.length;

        // //Space Optimization
        // //Time Complexity - O(n)
        // //Space Complexity - O(1)
        // int minValue = prices[0];
        // int maxProfit = 0;

        // for(int i = 1; i<n ; i++) {
        //     if(prices[i] > minValue) {
        //         maxProfit += (prices[i] - minValue);
        //     }
        //     minValue = prices[i];
        // }   

        // return maxProfit;

        //Tabulation
        //Time Complexity - O(n)
        //Space Complexity - O(n)
        int dp[][] = new int[n+1][2];

        for(int i = n-1 ; i>=0 ; i--) {
            dp[i][1] = Math.max(-prices[i] + dp[i+1][0] , dp[i+1][1]);
            dp[i][0] = Math.max(prices[i] - fee + dp[i+1][1] , dp[i+1][0]);
        }

        return dp[0][1];

        // // Memoization
        // // Time Complexity - O(n)
        // // Space Complexity - O(n + n)
        // int dp[][] = new int[n][2];

        // for(int i = 0 ; i<n ; i++) {
        //     dp[i][0] = -1;
        //     dp[i][1] = -1;
        // }

        // dp[0][1] = memoize(prices , 0 , 1 , dp , n , fee);

        // return dp[0][1];

        // // Brute Force
        // // Time Complexity - O(2^n)
        // // Space Complexity - O(n)
        // findMaxProfit(prices , n , 1 , 0 , 0 , fee);
        // return maxProfit;
    }

    // public static int memoize(int prices[] , int idx , int buy , int dp[][] , int n , int fee) {
    //     if(idx == n) {
    //         return 0;
    //     }

    //     if(dp[idx][buy] != -1) return dp[idx][buy];

    //     if(buy == 1) {
    //         dp[idx][1] = Math.max(
    //             -prices[idx] + memoize(prices , idx + 1 , 0 , dp , n , fee) , memoize(prices , idx + 1 , 1 , dp , n , fee)
    //         );
    //     }
    //     else {
    //         dp[idx][0] = Math.max(
    //             prices[idx] - fee + memoize(prices, idx + 1 , 1 , dp , n , fee) , memoize(prices , idx + 1 , 0 , dp , n , fee)
    //         );
    //     }

    //     return dp[idx][buy];
    // }

    // public void findMaxProfit(int prices[] , int n , int buy , int idx , int currSum , int fee) {
    //     if(idx == n) {
    //         maxProfit = Math.max(maxProfit , currSum);
    //         return;
    //     }

    //     if(buy == 1) {
    //         findMaxProfit(prices , n , 0 , idx + 1 , currSum - prices[idx] , fee);
    //         findMaxProfit(prices , n , 1 , idx + 1 , currSum , fee);
    //     }
    //     else {
    //         findMaxProfit(prices , n , 1 , idx + 1 , currSum + prices[idx] - fee , fee);
    //         findMaxProfit(prices , n , 0 , idx + 1 , currSum , fee);
    //     }
    // }

}