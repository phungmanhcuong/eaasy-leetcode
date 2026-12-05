class Solution {
    public String shortestSuperstring(String[] words) {
        int n = words.length;
        // overlap[i][j]: longest suffix of words[i] that is a prefix of words[j]
        int[][] overlap = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                }
                for (int k = Math.min(words[i].length(), words[j].length()); k > 0; k--) {
                    if (words[i].endsWith(words[j].substring(0, k))) {
                        overlap[i][j] = k;
                        break;
                    }
                }
            }
        }
        // best[mask][last]: largest total overlap of an ordering of the words in mask that ends with `last`
        int[][] best = new int[1 << n][n];
        int[][] parent = new int[1 << n][n];
        for (int mask = 1; mask < (1 << n); mask++) {
            Arrays.fill(parent[mask], -1);
            for (int last = 0; last < n; last++) {
                if ((mask >> last & 1) == 0) {
                    continue;
                }
                int prevMask = mask ^ (1 << last);
                for (int p = 0; p < n; p++) {
                    if ((prevMask >> p & 1) == 1) {
                        int value = best[prevMask][p] + overlap[p][last];
                        if (parent[mask][last] == -1 || value > best[mask][last]) {
                            best[mask][last] = value;
                            parent[mask][last] = p;
                        }
                    }
                }
            }
        }
        int full = (1 << n) - 1;
        int last = 0;
        for (int i = 1; i < n; i++) {
            if (best[full][i] > best[full][last]) {
                last = i;
            }
        }
        // walk the parent pointers back to recover the order
        int[] order = new int[n];
        int mask = full;
        for (int pos = n - 1; pos >= 0; pos--) {
            order[pos] = last;
            int p = parent[mask][last];
            mask ^= 1 << last;
            last = p;
        }
        StringBuilder sb = new StringBuilder(words[order[0]]);
        for (int pos = 1; pos < n; pos++) {
            sb.append(words[order[pos]].substring(overlap[order[pos - 1]][order[pos]])); // skip the shared part
        }
        return sb.toString();
    }
}
