class Solution {
    public int projectionArea(int[][] grid) {
        int n = grid.length;
        int total = 0;

        for (int i = 0; i < n; i++) {
            int rowMax = 0;
            int colMax = 0;

            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0) {
                    total++; // top view: one unit per non-zero cell
                }
                rowMax = Math.max(rowMax, grid[i][j]); // tallest tower in row i
                colMax = Math.max(colMax, grid[j][i]); // tallest tower in column i
            }

            total += rowMax + colMax;
        }

        return total;
    }
}