class Solution {
    int totalCnt = 0;
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;

        //Space Optimization

        int dp[] = new int[2001];

        if(1000 + nums[0] < 2001) dp[nums[0]+1000] += 1;
        if(1000 - nums[0] >= 0) dp[-nums[0]+1000] += 1;

        for(int idx = 1 ; idx < n ; idx++) {
            int cur[] = new int[2001];
            for(int t = 0 ; t < 2001 ; t++) {
                if(t >= nums[idx]) cur[t] += dp[t-nums[idx]];
                if((t + nums[idx]) < 2001) cur[t] += dp[t+nums[idx]];
            }
            dp = cur;
        }

        return dp[target + 1000];

        //Tabulation
        // int dp[][] = new int[n][2001];

        // if(1000 + nums[0] < 2001) dp[0][nums[0]+1000] += 1;
        // if(1000 - nums[0] >= 0) dp[0][-nums[0]+1000] += 1;

        // for(int idx = 1 ; idx < n ; idx++) {
        //     for(int t = 0 ; t < 2001 ; t++) {
        //         if(t >= nums[idx]) dp[idx][t] += dp[idx-1][t-nums[idx]];
        //         if((t + nums[idx]) < 2001) dp[idx][t] += dp[idx-1][t+nums[idx]];
        //     }
        // }

        // return dp[n-1][target + 1000];

        //Memoization
        // from idx 0 ... idx , count of expressions that makes target

        // int dp[][] = new int[n][2001];

        // for(int d[] : dp) Arrays.fill(d , -1);

        // dp[n-1][target+1000] = memoize(nums , target + 1000 , dp , n-1);

        // return dp[n-1][target + 1000];

        //Brute Force
        //O(2^n) O(n)
        // findAllExpressions(nums , target , n-1);
        // return totalCnt;
    }

    public int memoize(int nums[] , int target , int dp[][] , int idx) {
        if(target < 0 || target >= 2001) return 0;

        if(idx == 0) {
            int ways = 0;
            if((target - nums[idx]) == 1000) ways++;
            if((target + nums[idx]) == 1000) ways++;
            return ways;
        }

        if(dp[idx][target] != -1) return dp[idx][target];

        int case1 = memoize(nums , target - nums[idx] , dp , idx - 1);
        int case2 = memoize(nums , target + nums[idx] , dp , idx - 1);

        dp[idx][target] = case1 + case2;

        return dp[idx][target];
    }

    public void findAllExpressions(int nums[] , int target , int idx) {
        if(idx < 0) {
            if(target == 0) totalCnt++;
            return;
        }

        findAllExpressions(nums , target - nums[idx] , idx - 1);
        findAllExpressions(nums , target + nums[idx] , idx - 1);
    }

}