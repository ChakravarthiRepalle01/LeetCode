class Solution {
    boolean foundStatus = false;

    public boolean canPartition(int[] arr) {
        int n = arr.length;

        int totalSum = 0;

        for(int i : arr) totalSum += i;

        if(totalSum%2 != 0) return false;

        int target = totalSum/2;

        if(target == 0) return true;

        //Space Optimization

        boolean dp[] = new boolean[target+1];

        if(arr[0] <= target) dp[arr[0]] = true;
        dp[0] = true;

        for(int i = 1; i<n ; i++) {
            boolean cur[] = new boolean[target+1];
            cur[0] = true;
            for(int t = 1 ; t<=target ; t++) {
                boolean notTake = dp[t];
                boolean take = false;
                if(arr[i] <= t) take = dp[t-arr[i]];
                cur[t] = notTake | take;
            }
            dp = cur;
        }

        return dp[target];

        //Tabulation
        //Time Complexity - O(n*target)
        //Space Complexity - O(1)
        // boolean dp[][] = new boolean[n+1][5001];

        // dp[0][arr[0]] = true;
        // dp[0][0] = true;

        // for(int i = 1 ; i<n ; i++) {
        //     dp[i][0] = true;
        //     for(int t = 1 ; t<=target ; t++) {
        //         boolean notTake = dp[i-1][t];
        //         boolean take = false;
        //         if(arr[i] <= t) take = dp[i-1][t-arr[i]];
        //         dp[i][t] = notTake | take;
        //     }
        // }

        // return dp[n-1][target];

        //Memoization
        //Time Complexity - O(n*target)
        //Space Complexity - O(1 + n)
        // int dp[][] = new int[101][5001];

        // for(int d[] : dp) Arrays.fill(d , -1);

        // dp[n-1][target] = memoize(arr , target , n-1 , dp);

        // return (dp[n-1][target] == 1);

        // //Brute Force
        // //Time Complexity - O(2^n)
        // //Space Complexity - O(n)
        // findValidSumsPossible(arr , target , 0 , 0);
        // return foundStatus;
    }

    public static int memoize(int arr[] , int target , int idx , int dp[][]) {
        if(idx < 0) {
            if(target == 0) return 1;
            else return 0;
        }

        if(dp[idx][target] != -1) return dp[idx][target];

        int notTake = memoize(arr , target , idx - 1 , dp);
        int take = 0;

        if(target >= arr[idx]) {
            take = memoize(arr , target - arr[idx] , idx - 1, dp);
        }

        return (dp[idx][target] = take | notTake);
    }

    public void findValidSumsPossible(int arr[] , int target , int currSum , int idx) {

        if(foundStatus || currSum > target) return;

        if(currSum == target) {
            foundStatus = true;
            return;
        }

        if(idx == arr.length) return;

        findValidSumsPossible(arr , target , currSum + arr[idx] , idx+1);
        findValidSumsPossible(arr , target , currSum , idx+1);
    }

}
