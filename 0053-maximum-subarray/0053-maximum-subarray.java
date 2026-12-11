class Solution {
    public int maxSubArray(int[] nums) {
        //Memoization
        //Without Recalc Already Calc result , just reuse it
        int n = nums.length;

        int dp[] = new int[n];

        Arrays.fill(dp , Integer.MIN_VALUE);

        int maxSum = Integer.MIN_VALUE;

        for(int i = 0 ; i<n ; i++) {
            maxSum = Math.max(maxSum , memoize(nums , dp , i));
        }

        return maxSum;
    }

    public static int memoize(int nums[] , int dp[] , int idx) {
        if(idx == 0) return nums[0];

        if(dp[idx] != Integer.MIN_VALUE) return dp[idx];

        dp[idx] = Math.max(nums[idx] , memoize(nums , dp , idx - 1) + nums[idx]);

        return dp[idx];
    }

}