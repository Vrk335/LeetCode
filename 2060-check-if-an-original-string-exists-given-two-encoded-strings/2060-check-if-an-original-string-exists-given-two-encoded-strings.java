class Solution {
    private String s1, s2;
    private int n, m;
    private byte[][][] memo; // 0 = unknown, 1 = true, 2 = false

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        memo = new byte[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    // diff = (length produced by s1 so far) - (length produced by s2 so far)
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;

        if (memo[i][j][diff + 1000] != 0) {
            return memo[i][j][diff + 1000] == 1;
        }

        boolean res = false;

        if (diff == 0) {
            if (i < n && Character.isDigit(s1.charAt(i))) {
                // s1 starts a number: try reading 1 to 3 digits
                int num = 0;
                for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + num)) { res = true; break; }
                }
            } else if (j < m && Character.isDigit(s2.charAt(j))) {
                // s2 starts a number
                int num = 0;
                for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - num)) { res = true; break; }
                }
            } else if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                // both are letters and must match exactly
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            // s1 is ahead, so s2 has to catch up
            if (j < m) {
                if (Character.isDigit(s2.charAt(j))) {
                    int num = 0;
                    for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                        num = num * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - num)) { res = true; break; }
                    }
                } else {
                    // s2 letter matches one of the wildcard characters from s1
                    res = dfs(i, j + 1, diff - 1);
                }
            }
        } else {
            // diff < 0: s2 is ahead, so s1 has to catch up
            if (i < n) {
                if (Character.isDigit(s1.charAt(i))) {
                    int num = 0;
                    for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                        num = num * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + num)) { res = true; break; }
                    }
                } else {
                    res = dfs(i + 1, j, diff + 1);
                }
            }
        }

        memo[i][j][diff + 1000] = (byte) (res ? 1 : 2);
        return res;
    }
}