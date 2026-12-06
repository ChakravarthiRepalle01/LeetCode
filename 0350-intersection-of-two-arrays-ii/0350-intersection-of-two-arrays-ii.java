class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i<n1 ; i++) {
            map.merge(nums1[i] , 1 , Integer::sum);
        }

        List<Integer> list = new ArrayList<>();

        for(int i = 0 ; i<n2 ; i++) {
            if(map.containsKey(nums2[i])) {
                list.add(nums2[i]);
                map.merge(nums2[i] , -1 , Integer::sum);
                if(map.get(nums2[i]) == 0) map.remove(nums2[i]);
            }
        }
        
        int[] ans = list.stream().mapToInt(Integer::intValue).toArray();

        return ans;
    }
}