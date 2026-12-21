class Solution {
    public int singleNumber(int[] nums) {
        int ones = 0;  // bits that have appeared 1 time (mod 3)
        int twos = 0;  // bits that have appeared 2 times (mod 3)

        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }
}