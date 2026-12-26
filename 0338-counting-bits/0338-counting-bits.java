class Solution {
    public int[] countBits(int n) {
        int ans[] = new int[n+1];

        for(int i = 0 ; i<=n ; i++) {
            int totalOnes = 0;
            int temp = i;

            while(temp > 0) {
                totalOnes += temp%2;
                temp /= 2;
            }

            ans[i] = totalOnes;
        }
        return ans;
    }
}