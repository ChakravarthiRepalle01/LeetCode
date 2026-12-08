class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long prefixSum[] = new long[n];

        prefixSum[0] = nums[0];

        for(int i = 1 ; i<n ; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        int finalAns = n;
        int minDiff = Integer.MAX_VALUE;

        for(int i = 0 ; i<n ; i++) {
            long avgBefore = prefixSum[i]/(i+1);
            long avgAfter = 0;

            if(i<(n-1)) avgAfter = (prefixSum[n-1] - prefixSum[i])/(n - i - 1);

            int avgDiff = (int)Math.abs(avgAfter - avgBefore);

            if(avgDiff < minDiff) {
                minDiff = avgDiff;
                finalAns = i;
            }
        }
        
        return finalAns;
    }
}