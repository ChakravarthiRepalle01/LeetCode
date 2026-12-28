class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        int median = nums[n/2];

        int totalMoves = 0;

        for(int i = 0 ; i<n ; i++) totalMoves += Math.abs(nums[i] - median);

        return totalMoves;
    }
}