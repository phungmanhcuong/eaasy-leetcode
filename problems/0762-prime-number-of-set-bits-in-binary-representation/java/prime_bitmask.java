class Solution {
    public int countPrimeSetBits(int left, int right) {
        // bit p of the mask is set exactly when p is prime (p = 2, 3, 5, 7, 11, 13, 17, 19)
        final int mask = (1 << 2) | (1 << 3) | (1 << 5) | (1 << 7) | (1 << 11) | (1 << 13) | (1 << 17) | (1 << 19);
        int count = 0;
        for (int x = left; x <= right; x++) {
            count += mask >> Integer.bitCount(x) & 1;
        }
        return count;
    }
}
