class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1); // append the lowest bit of n to res
            n >>>= 1; // unsigned shift: the sign bit must not be copied in
        }
        return res;
    }
}
