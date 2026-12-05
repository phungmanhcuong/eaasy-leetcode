class Solution {
    public boolean isPowerOfFour(int n) {
        // one bit set (power of two), and that bit sits at an even position: 0x55555555 = 0101...0101
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}
