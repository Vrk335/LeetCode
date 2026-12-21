class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> digits = new ArrayList<>();
        int[] fact = new int[n + 1];
        fact[0] = 1;

        for (int i = 1; i <= n; i++) {
            digits.add(i);
            fact[i] = fact[i - 1] * i;
        }

        k--; // convert to 0-indexed

        StringBuilder sb = new StringBuilder();

        for (int i = n; i >= 1; i--) {
            int blockSize = fact[i - 1];   // permutations per leading digit
            int index = k / blockSize;     // which digit leads this block

            sb.append(digits.remove(index));

            k %= blockSize;
        }

        return sb.toString();
    }
}