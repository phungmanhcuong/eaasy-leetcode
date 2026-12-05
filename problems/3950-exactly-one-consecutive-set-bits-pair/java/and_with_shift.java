class Solution {
    public boolean consecutiveSetBits(int n) {
        return Integer.bitCount(n & (n >> 1)) == 1; // one 1 per pair of neighbouring 1s
    }
}
