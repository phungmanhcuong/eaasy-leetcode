class Solution {
    public char kthCharacter(long k, int[] operations) {
        long pos = k - 1; // 0-based position
        int shift = 0;
        for (int i = 0; i < operations.length && i < 63; i++) {
            if ((pos >> i & 1) == 1) { // in the second half made by operation i
                shift += operations[i];
            }
        }
        return (char) ('a' + shift % 26);
    }
}
