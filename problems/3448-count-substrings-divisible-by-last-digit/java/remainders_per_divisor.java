class Solution {
    public long countSubstrings(String s) {
        long[][] count = new long[10][]; // count[d][r]: substrings ending here with value mod d = r
        for (int d = 1; d <= 9; d++) {
            count[d] = new long[d];
        }
        long total = 0;
        for (char ch : s.toCharArray()) {
            int c = ch - '0';
            for (int d = 1; d <= 9; d++) {
                long[] next = new long[d];
                for (int r = 0; r < d; r++) {
                    next[(r * 10 + c) % d] += count[d][r]; // extend every substring by this digit
                }
                next[c % d]++; // the substring made of this digit alone
                count[d] = next;
            }
            if (c != 0) {
                total += count[c][0]; // divisible by its last digit
            }
        }
        return total;
    }
}
