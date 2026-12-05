class Solution {
    public int minimizeConcatenatedLength(String[] words) {
        final int none = Integer.MAX_VALUE / 2;
        int[][] best = new int[26][26]; // best[first][last]: shortest joined string with these end letters
        for (int[] row : best) {
            Arrays.fill(row, none);
        }
        best[words[0].charAt(0) - 'a'][words[0].charAt(words[0].length() - 1) - 'a'] = words[0].length();
        for (int i = 1; i < words.length; i++) {
            String w = words[i];
            int wf = w.charAt(0) - 'a';
            int wl = w.charAt(w.length() - 1) - 'a';
            int[][] next = new int[26][26];
            for (int[] row : next) {
                Arrays.fill(row, none);
            }
            for (int f = 0; f < 26; f++) {
                for (int l = 0; l < 26; l++) {
                    if (best[f][l] == none) {
                        continue;
                    }
                    int right = best[f][l] + w.length() - (l == wf ? 1 : 0); // word on the right
                    next[f][wl] = Math.min(next[f][wl], right);
                    int left = best[f][l] + w.length() - (wl == f ? 1 : 0); // word on the left
                    next[wf][l] = Math.min(next[wf][l], left);
                }
            }
            best = next;
        }
        int ans = none;
        for (int[] row : best) {
            for (int v : row) {
                ans = Math.min(ans, v);
            }
        }
        return ans;
    }
}
