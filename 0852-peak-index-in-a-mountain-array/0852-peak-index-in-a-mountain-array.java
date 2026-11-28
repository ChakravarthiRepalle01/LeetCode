class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        int n = nums.length;

        int low = 1;
        int high = n-2;
        int mid;

        while(low <= high) {
            mid = low + (high - low)/2;

            if(nums[mid] > nums[mid+1] && nums[mid-1] < nums[mid]) {
                return mid;
            }
            else if(nums[mid] < nums[mid+1] && nums[mid-1] < nums[mid]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}