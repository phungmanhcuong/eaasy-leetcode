class Solution {
    public int minAllOneMultiple(int k) {
        if (k % 2 == 0 || k % 5 == 0) {
            return -1; // a number made of 1s ends in 1: never even, never a multiple of 5
        }
        int r = 0;
        for (int len = 1; len <= k; len++) {
            r = (r * 10 + 1) % k; // the remainder of 11...1 with len ones
            if (r == 0) {
                return len;
            }
        }
        return -1;
    }
}
