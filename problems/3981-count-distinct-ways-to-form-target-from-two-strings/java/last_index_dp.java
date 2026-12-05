class Solution {
    public int interleaveCharacters(String word1, String word2, String target) {
        final long mod = 1_000_000_007L;
        int l1 = word1.length();
        int l2 = word2.length();
        long[][] ways = new long[l1 + 1][l2 + 1]; // a: last word1 index + 1, b: last word2 index + 1 (0 = none)
        ways[0][0] = 1;
        for (char ch : target.toCharArray()) {
            long[][] next = new long[l1 + 1][l2 + 1];
            for (int b = 0; b <= l2; b++) { // take this letter from word1
                long run = 0; // ways with last word1 index before a2
                for (int a2 = 0; a2 < l1; a2++) {
                    run = (run + ways[a2][b]) % mod;
                    if (word1.charAt(a2) == ch) {
                        next[a2 + 1][b] = (next[a2 + 1][b] + run) % mod;
                    }
                }
            }
            for (int a = 0; a <= l1; a++) { // take this letter from word2
                long run = 0;
                for (int b2 = 0; b2 < l2; b2++) {
                    run = (run + ways[a][b2]) % mod;
                    if (word2.charAt(b2) == ch) {
                        next[a][b2 + 1] = (next[a][b2 + 1] + run) % mod;
                    }
                }
            }
            ways = next;
        }
        long total = 0;
        for (int a = 1; a <= l1; a++) {
            for (int b = 1; b <= l2; b++) {
                total = (total + ways[a][b]) % mod; // used both words
            }
        }
        return (int) total;
    }
}
