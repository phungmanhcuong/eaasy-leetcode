class Solution {
    public int distinctSubseqII(String s) {
        final long mod = 1_000_000_007;
        long[] ends = new long[26]; // ends[c]: distinct non-empty subsequences seen so far that end with letter c
        for (char ch : s.toCharArray()) {
            long total = 1; // the one-letter subsequence
            for (long e : ends) {
                total += e; // every earlier subsequence extended by this letter
            }
            ends[ch - 'a'] = total % mod; // replaces the old count: all old ones are produced again
        }
        long answer = 0;
        for (long e : ends) {
            answer += e;
        }
        return (int) (answer % mod);
    }
}
