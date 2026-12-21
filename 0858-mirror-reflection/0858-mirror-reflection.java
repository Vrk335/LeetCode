class Solution {
    public int mirrorReflection(int p, int q) {
        // Reduce to lowest terms so we find the FIRST receptor hit
        while (p % 2 == 0 && q % 2 == 0) {
            p /= 2;
            q /= 2;
        }

        if (p % 2 == 0) return 2;   // p even, q odd
        if (q % 2 == 0) return 0;   // p odd, q even
        return 1;                   // both odd
    }
}