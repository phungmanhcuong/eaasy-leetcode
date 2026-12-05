class Solution {
    public int distinctSubseqII(String s) {
        final long mod = 1_000_000_007;
        long total = 1; // distinct subsequences of the prefix, including the empty one
        long[] before = new long[26]; // the value of `total` just before the previous occurrence of each letter
        for (char ch : s.toCharArray()) {
            long previous = total;
            // keep all old ones, append the letter to all of them; those created the same way last time repeat
            total = (2 * total - before[ch - 'a'] + mod) % mod;
            before[ch - 'a'] = previous;
        }
        return (int) ((total - 1 + mod) % mod); // drop the empty subsequence
    }
}
