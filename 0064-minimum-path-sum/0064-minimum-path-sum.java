class Solution {
    int minPathSum = Integer.MAX_VALUE;
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        //Memoization
        //represents minPathSum to reach i,j
        int dp[][] = new int[m][n];

        for(int d[] : dp) Arrays.fill(d , -1);

        dp[m-1][n-1] = memoize(grid , dp , m-1 , n-1);

        return dp[m-1][n-1];

        // //Brute Force
        // //O(2^m) O(n)
        // findAllPathSums(grid , m-1 , n-1 , 0);
        // return minPathSum;
    }

    public int memoize(int grid[][] , int dp[][] , int row , int col) {
        if(row < 0 || col < 0) return Integer.MAX_VALUE;

        if(row == 0 && col == 0) return grid[0][0];

        if(dp[row][col] != -1) return dp[row][col];

        dp[row][col] = grid[row][col] + Math.min(memoize(grid , dp , row - 1 , col) , memoize(grid , dp , row , col - 1));

        return dp[row][col];
    }

    public void findAllPathSums(int grid[][] , int row , int col , int totalSum) {
        if(row < 0 || col < 0) return;

        if(row == 0 && col == 0) {
            totalSum += grid[row][col];
            minPathSum = Math.min(minPathSum , totalSum);
            return;
        }

        findAllPathSums(grid , row , col - 1 , totalSum + grid[row][col]);
        findAllPathSums(grid , row - 1 , col , totalSum + grid[row][col]);
    }

}