class Solution {
    public int rearrangeSticks(int n, int k) {
        final int MOD = 1_000_000_007;

        // dp[i][j] = arrangements of i sticks with exactly j visible
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                // Case 1: the shortest stick is placed at the front (always visible)
                // Case 2: the shortest stick is placed in any of the other (i - 1) slots (hidden)
                dp[i][j] = (dp[i - 1][j - 1] + (long) (i - 1) * dp[i - 1][j]) % MOD;
            }
        }

        return (int) dp[n][k];
    }
}