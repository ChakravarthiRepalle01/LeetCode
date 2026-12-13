class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;

        int dpMax[] = new int[n];
        int dpMin[] = new int[n];

        int ans = nums[0];
        dpMax[0] = nums[0];
        dpMin[0] = nums[0];

        for(int i = 1; i<n ; i++) {
            if(nums[i-1] == 0) {
                ans = Math.max(ans , 0);
                dpMax[i] = nums[i];
                dpMin[i] = nums[i];
            }
            else {
                dpMax[i] = Math.max(nums[i] , Math.max(dpMax[i-1]*nums[i] , dpMin[i-1]*nums[i]));
                dpMin[i] = Math.min(nums[i] , Math.min(dpMax[i-1]*nums[i] , dpMin[i-1]*nums[i]));
            }

            ans = Math.max(ans , Math.max(dpMax[i] , dpMax[i]));
        }

        return ans;
    }
}