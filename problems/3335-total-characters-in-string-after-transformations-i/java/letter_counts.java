class Solution {
    public int lengthAfterTransformations(String s, int t) {
        final long mod = 1_000_000_007;
        long[] count = new long[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        for (int step = 0; step < t; step++) {
            long[] next = new long[26];
            for (int c = 0; c < 25; c++) {
                next[c + 1] = count[c]; // every letter moves one up
            }
            next[0] = count[25]; // z becomes "ab"
            next[1] = (next[1] + count[25]) % mod;
            count = next;
        }
        long total = 0;
        for (long c : count) {
            total = (total + c) % mod;
        }
        return (int) total;
    }
}
