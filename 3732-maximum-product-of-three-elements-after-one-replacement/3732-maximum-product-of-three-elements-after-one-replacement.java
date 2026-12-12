class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        int maxThresh = (int)Math.pow(10 , 5);
        int minThresh = -maxThresh;

        int maxElement = Integer.MIN_VALUE + 1;
        int secMaxElement = Integer.MIN_VALUE;

        int minElement = Integer.MAX_VALUE - 1;
        int secMinElement = Integer.MAX_VALUE;

        int nonZeroCount = 0;

        for(int i = 0 ; i<n ; i++) {
            if(nums[i] != 0) {
                nonZeroCount++;

                if(nums[i] > maxElement) {
                    secMaxElement = maxElement;
                    maxElement = nums[i];
                }
                else if(nums[i] > secMaxElement && nums[i] <= maxElement) {
                    secMaxElement = nums[i];
                }

                if(nums[i] < minElement) {
                    secMinElement = minElement;
                    minElement = nums[i];
                }
                else if(nums[i] < secMinElement && nums[i] >= minElement) {
                    secMinElement = nums[i];
                }
            }
        }

        if(nonZeroCount <= 1) return 0;

        long case1 = 1L * maxElement * secMaxElement * maxThresh;
        long case2 = 1L * minElement * secMinElement * maxThresh;
        long case3 = 1L * maxElement * minElement * minThresh;

        return Math.max(case1 , Math.max(case2 , case3));
    }
}