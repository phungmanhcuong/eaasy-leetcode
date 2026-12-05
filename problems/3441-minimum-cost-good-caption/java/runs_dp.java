class Solution {
    public String minCostGoodCaption(String caption) {
        int n = caption.length();
        if (n < 3) {
            return "";
        }
        final int inf = Integer.MAX_VALUE / 2;
        int[][][] best = new int[n + 1][26][4]; // run length l in 1..3 (3 means 3 or more)
        for (int c = 0; c < 26; c++) {
            best[n][c][3] = 0; // the last run must be 3 or longer
            best[n][c][1] = inf;
            best[n][c][2] = inf;
        }
        int[] minNext = new int[n + 1]; // smallest best[i][d][1] over d, and the second smallest
        int[] argNext = new int[n + 1];
        int[] secondNext = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int s = caption.charAt(i) - 'a';
            for (int c = 0; c < 26; c++) {
                for (int l = 1; l <= 3; l++) {
                    int go;
                    if (i == n - 1) {
                        go = l == 3 ? 0 : inf; // the string ends here
                    } else {
                        go = best[i + 1][c][Math.min(l + 1, 3)]; // same letter continues the run
                        if (l == 3) { // a new letter may start
                            int other = argNext[i + 1] != c ? minNext[i + 1] : secondNext[i + 1];
                            go = Math.min(go, other);
                        }
                    }
                    best[i][c][l] = go >= inf ? inf : go + Math.abs(s - c);
                }
            }
            int m1 = inf;
            int m2 = inf;
            int a1 = -1;
            for (int c = 0; c < 26; c++) {
                int v = best[i][c][1];
                if (v < m1) {
                    m2 = m1;
                    m1 = v;
                    a1 = c;
                } else if (v < m2) {
                    m2 = v;
                }
            }
            minNext[i] = m1;
            argNext[i] = a1;
            secondNext[i] = m2;
        }
        // build the answer from the left: always the smallest letter that keeps the least cost
        StringBuilder sb = new StringBuilder();
        int c = 0;
        for (int d = 1; d < 26; d++) {
            if (best[0][d][1] < best[0][c][1]) {
                c = d;
            }
        }
        int l = 1;
        sb.append((char) ('a' + c));
        for (int i = 1; i < n; i++) {
            int target = best[i - 1][c][l] - Math.abs(caption.charAt(i - 1) - 'a' - c); // cost left for i..
            int pick = -1;
            int pickL = 0;
            for (int d = 0; d < 26 && pick == -1; d++) {
                if (d == c && best[i][c][Math.min(l + 1, 3)] == target) {
                    pick = d;
                    pickL = Math.min(l + 1, 3);
                } else if (d != c && l == 3 && best[i][d][1] == target) {
                    pick = d;
                    pickL = 1;
                }
            }
            c = pick;
            l = pickL;
            sb.append((char) ('a' + c));
        }
        return sb.toString();
    }
}
