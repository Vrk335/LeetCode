class Solution {
    public int[] closestPrimes(int left, int right) {
        // Sieve of Eratosthenes up to right
        boolean[] isComposite = new boolean[right + 1];
        isComposite[0] = true;
        if (right >= 1) isComposite[1] = true;

        for (int i = 2; (long) i * i <= right; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= right; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        int prev = -1;
        int bestGap = Integer.MAX_VALUE;
        int[] ans = {-1, -1};

        for (int i = Math.max(left, 2); i <= right; i++) {
            if (!isComposite[i]) {
                if (prev != -1 && i - prev < bestGap) {
                    bestGap = i - prev;
                    ans[0] = prev;
                    ans[1] = i;
                }
                prev = i;
            }
        }

        return ans;
    }
}