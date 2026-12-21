class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // positions where both bits are 1 produce a carry
            a = a ^ b;                // add without carrying
            b = carry;                // carry gets added in the next round
        }

        return a;
    }
}