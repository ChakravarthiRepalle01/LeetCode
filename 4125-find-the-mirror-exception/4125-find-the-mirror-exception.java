class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        int n = nums.length;

        for(int i = 0 ; i<n ; i++) {
            set.add(nums[i]);
        }

        for(int i = 0 ; i<n ; i++) {
            int num = nums[i];
            int temp = 0;

            while(num > 0) {
                int k = num%10;
                temp = temp*10 + k;
                num /= 10;
            } 

            if(!set.contains(temp)) return nums[i];
        }

        return -1;

    }
}