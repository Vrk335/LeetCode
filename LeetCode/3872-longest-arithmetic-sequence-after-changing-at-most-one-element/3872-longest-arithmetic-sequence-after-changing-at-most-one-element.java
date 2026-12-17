class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] left = new int[n];   // longest arithmetic run ending at i
        int[] right = new int[n];  // longest arithmetic run starting at i

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);                          // no replacement
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);       // extend left run
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);  // extend right run

            if (i >= 1 && i <= n - 2) {
                long gap = (long) nums[i + 1] - nums[i - 1];

                long d1 = 0, d2 = 0;
                boolean leftFits = false, rightFits = false;

                if (left[i - 1] >= 2) {
                    d1 = (long) nums[i - 1] - nums[i - 2];
                    leftFits = (gap == 2 * d1);
                }
                if (right[i + 1] >= 2) {
                    d2 = (long) nums[i + 2] - nums[i + 1];
                    rightFits = (gap == 2 * d2);
                }

                if (leftFits) ans = Math.max(ans, left[i - 1] + 2);
                if (rightFits) ans = Math.max(ans, right[i + 1] + 2);
                if (leftFits && rightFits && d1 == d2) {
                    ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                }
            }
        }

        return ans;
    }
}