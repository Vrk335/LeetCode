class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();

        // pre[i]: position in t just after greedily matching s[0..i-1] from the left
        // (n + 1 means it can't be matched)
        int[] pre = new int[m + 1];
        Arrays.fill(pre, n + 1);
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) j++;
            if (j == n) break;
            j++;
            pre[i + 1] = j;
        }

        // suf[i]: index in t where s[i] sits when s[i..m-1] is matched greedily from the right
        // (-1 means it can't be matched)
        int[] suf = new int[m + 1];
        Arrays.fill(suf, -1);
        suf[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) break;
            suf[i] = j;
            j--;
        }

        // s is already a subsequence, no replacement needed
        if (pre[m] <= n) return true;

        // Try replacing s[i]: some position p in t must fit between the two matches
        for (int i = 0; i < m; i++) {
            if (pre[i] < suf[i + 1]) {
                return true;
            }
        }

        return false;
    }
}