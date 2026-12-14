class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int result = count(grid, m, n);

        // Flip the grid upside down so inverse pyramids become regular ones
        int[][] flipped = new int[m][n];
        for (int i = 0; i < m; i++) {
            flipped[i] = grid[m - 1 - i];
        }

        result += count(flipped, m, n);
        return result;
    }

    // Counts pyramids (apex at top) in the grid
    private int count(int[][] grid, int m, int n) {
        // dp[i][j] = height of the largest pyramid with apex at (i, j)
        int[][] dp = new int[m][n];
        int total = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                               Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }

                // A max height of h gives h - 1 pyramids (heights 2..h)
                if (dp[i][j] > 1) {
                    total += dp[i][j] - 1;
                }
            }
        }

        return total;
    }
}