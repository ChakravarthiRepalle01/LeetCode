class Solution {
    public String kthDistinct(String[] arr, int k) {
        int currCount = 0;
        int n = arr.length;

        HashMap<String , Integer> map = new HashMap<>();

        for(int i = 0 ; i<n ; i++) {
            map.merge(arr[i] , 1 , Integer::sum);
        }

        for(int i = 0 ; i<n ; i++) {
            if(map.get(arr[i]) == 1) {
                currCount++;
                if(currCount == k) return arr[i];
            }
        }

        return "";
    }
}