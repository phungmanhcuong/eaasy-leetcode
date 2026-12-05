class Solution {
    public int numWays(String[] words, String target) {
        final long mod = 1_000_000_007;
        int cols = words[0].length();
        int t = target.length();
        int[][] count = new int[cols][26]; // count[k][c]: words with letter c in column k
        for (String w : words) {
            for (int k = 0; k < cols; k++) {
                count[k][w.charAt(k) - 'a']++;
            }
        }
        long[] ways = new long[t + 1]; // ways[i]: ways to build target[0..i) from the columns seen so far
        ways[0] = 1;
        for (int k = 0; k < cols; k++) {
            for (int i = Math.min(t, k + 1); i >= 1; i--) { // backwards: column k supplies at most one letter
                ways[i] = (ways[i] + ways[i - 1] * count[k][target.charAt(i - 1) - 'a']) % mod;
            }
        }
        return (int) ways[t];
    }
}
