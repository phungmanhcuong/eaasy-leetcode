class Solution {
    public int minOperations(String word1, String word2) {
        int n = word1.length();
        int[] best = new int[n + 1]; // best[j]: fewest operations for the first j letters
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int j = 1; j <= n; j++) {
            for (int i = 0; i < j; i++) { // the last piece is i .. j-1
                int asIs = fix(word1, word2, i, j, false);
                int reversed = 1 + fix(word1, word2, i, j, true);
                best[j] = Math.min(best[j], best[i] + Math.min(asIs, reversed));
            }
        }
        return best[n];
    }

    /** Replacements and swaps to turn word1[i..j) (maybe reversed) into word2[i..j). */
    private int fix(String a, String b, int i, int j, boolean rev) {
        int[][] wrong = new int[26][26]; // wrong[x][y]: positions with x but y wanted
        int mismatches = 0;
        for (int t = i; t < j; t++) {
            char x = rev ? a.charAt(i + j - 1 - t) : a.charAt(t);
            char y = b.charAt(t);
            if (x != y) {
                wrong[x - 'a'][y - 'a']++;
                mismatches++;
            }
        }
        int pairs = 0; // one swap fixes an (x -> y) together with a (y -> x)
        for (int x = 0; x < 26; x++) {
            for (int y = x + 1; y < 26; y++) {
                pairs += Math.min(wrong[x][y], wrong[y][x]);
            }
        }
        return mismatches - pairs; // each pair: 1 swap instead of 2 replacements
    }
}
