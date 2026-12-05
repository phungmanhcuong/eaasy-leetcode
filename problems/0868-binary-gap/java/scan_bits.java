class Solution {
    public int binaryGap(int n) {
        int best = 0;
        int last = -1; // position of the previous 1 bit
        for (int pos = 0; n > 0; pos++, n >>= 1) {
            if ((n & 1) == 1) {
                if (last >= 0) {
                    best = Math.max(best, pos - last);
                }
                last = pos;
            }
        }
        return best;
    }
}
