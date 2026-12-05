class Solution {
    public int[] evenOddBit(int n) {
        int[] res = new int[2]; // {1s at even positions, 1s at odd positions}
        for (int pos = 0; n > 0; pos++, n >>= 1) {
            res[pos % 2] += n & 1;
        }
        return res;
    }
}
