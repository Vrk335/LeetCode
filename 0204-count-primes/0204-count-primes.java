class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        // isComposite[i] == true means i is not prime
        boolean[] isComposite = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;

                // Start at i * i: smaller multiples were already marked
                // by smaller primes. Use long to avoid overflow.
                for (long j = (long) i * i; j < n; j += i) {
                    isComposite[(int) j] = true;
                }
            }
        }

        return count;
    }
}