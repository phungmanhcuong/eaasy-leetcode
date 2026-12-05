class Solution {
    public long minEnd(int n, int x) {
        long result = x;
        long rest = n - 1; // the value to write into the free bits
        for (long bit = 1; rest > 0; bit <<= 1) {
            if ((result & bit) == 0) { // a free spot (0 in x)
                if ((rest & 1) == 1) {
                    result |= bit;
                }
                rest >>= 1;
            }
        }
        return result;
    }
}
