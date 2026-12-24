class Solution {
    int maxSum = -1;
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length; 

        int totalSum = 0;

        for(int num : stones) totalSum += num;

        int target = totalSum/2;

        //Space Optimization
        //Time Complexity - O(n*target)
        //Space Complexity - O(target)
        int dp[] = new int[target + 1];

        for(int t = stones[0] ; t<=target ; t++) dp[t] = stones[0];

        for(int idx = 1 ; idx<n ; idx++) {
            int cur[] = new int[target + 1];
            for(int t = 1 ; t<=target ; t++) {
                int notTake = dp[t];
                int take = 0;

                if(stones[idx] <= t) take = stones[idx] + dp[t-stones[idx]];

                cur[t] = Math.max(take , notTake);
            }
            dp = cur;
        }

        return (totalSum - 2*dp[target]);

        //Tabulation
        //Time Complexity - O(n*target)
        //Space Complexity - O(n*target)
        // int dp[][] = new int[n + 1][target + 1];

        // for(int t = stones[0] ; t <= target ; t++) dp[0][t] = stones[0];

        // for(int idx = 1 ; idx < n ; idx++) {
        //     for(int t = 1 ; t<=target ; t++) {
        //         int notTake = dp[idx - 1][t];
        //         int take = 0;
                
        //         if(stones[idx] <= t) take = stones[idx] + dp[idx - 1][t - stones[idx]];

        //         dp[idx][t] = Math.max(take , notTake);
        //     }
        // }

        // return (totalSum - 2*dp[n-1][target]);

        // //Memoization
        // //Time Complexity - O(n*target)
        // //Space Complexity - O(n*target)
        // int dp[][] = new int[n+1][target+1];

        // for(int d[] : dp) Arrays.fill(d , -1);

        // dp[n-1][target] = memoize(stones , dp , target , n-1);

        // return (totalSum - 2*dp[n-1][target]);

        //Brute Force
        // findAllSubsets(stones , n , 0 , 0 , target);

        // int otherSum = totalSum - maxSum;

        // return (otherSum - maxSum);
    }

    public static int memoize(int arr[] , int dp[][] , int target , int idx) {
        if(idx == 0) {
            return arr[0] <= target ? arr[0] : 0;
        }

        if(dp[idx][target] != -1) return dp[idx][target];

        int notTake = memoize(arr , dp , target , idx - 1);
        int take = 0;

        if(arr[idx] <= target) {
            take = arr[idx] + memoize(arr , dp , target - arr[idx] , idx - 1);
        }

        dp[idx][target] = Math.max(take , notTake);

        return dp[idx][target];
    }

    public void findAllSubsets(int stones[] , int n , int idx , int currSum , int target) {
        if(currSum > target) return;

        if(idx == n) {
            maxSum = Math.max(maxSum , currSum);
            return;
        }

        findAllSubsets(stones , n , idx + 1 , currSum , target);
        findAllSubsets(stones , n , idx + 1 , currSum + stones[idx] , target);
    }    

}