class Solution {
    public int smallestRepunitDivByK(int k) {
        // A number made only of 1s is always odd and never ends in 5,
        // so it can't be divisible by an even k or a multiple of 5
        if (k % 2 == 0 || k % 5 == 0) {
            return -1;
        }

        int remainder = 0;

        for (int length = 1; length <= k; length++) {
            remainder = (remainder * 10 + 1) % k;

            if (remainder == 0) {
                return length;
            }
        }

        return -1;
    }
}