class Solution {
    public long maximizeSum(int[] nums, int k) {
        int n = nums.length;

        long totalSum = 0;

        int diff[] = new int[n];

        for(int i = 0 ; i<n ; i++) {
            totalSum += nums[i];

            int bigNum = reArrange(nums[i]);

            diff[i] = (bigNum - nums[i]);
        } 

        Arrays.sort(diff);

        for(int i = 0 ; i<k ; i++) {
            totalSum += diff[n-i-1];
        }
        
        return totalSum;
    }

    public static int reArrange(int n) {
        int digits[] = new int[10];
        
        while(n > 0) {
            int k = n%10;
            n /= 10;
            digits[k]++;
        }

        int bigNum = 0;

        for(int i = 9 ; i>=0 ; i--) {
            while(digits[i] > 0) {
                bigNum = bigNum*10 + i;
                digits[i]--;
            }
        }

        return bigNum;
    }   
}