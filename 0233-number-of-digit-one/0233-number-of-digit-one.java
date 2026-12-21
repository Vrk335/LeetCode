class Solution {
    public int countDigitOne(int n) {
        long count = 0;

        for (long place = 1; place <= n; place *= 10) {
            long higher = n / (place * 10);   // digits above the current place
            long current = (n / place) % 10;  // digit at the current place
            long lower = n % place;           // digits below the current place

            count += higher * place;

            if (current > 1) {
                count += place;
            } else if (current == 1) {
                count += lower + 1;
            }
        }

        return (int) count;
    }
}