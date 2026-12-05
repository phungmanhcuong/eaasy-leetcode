class Solution {
    private int[][] preA; // letter counts in the first half
    private int[][] preB; // letter counts in the flipped second half
    private int[] preBad; // positions where the two halves do not match

    public boolean[] canMakePalindromeQueries(String s, int[][] queries) {
        int n = s.length();
        int m = n / 2;
        preA = new int[26][m + 1];
        preB = new int[26][m + 1];
        preBad = new int[m + 1];
        for (int i = 0; i < m; i++) {
            char a = s.charAt(i);
            char b = s.charAt(n - 1 - i); // the letter that must match a
            for (int c = 0; c < 26; c++) {
                preA[c][i + 1] = preA[c][i];
                preB[c][i + 1] = preB[c][i];
            }
            preA[a - 'a'][i + 1]++;
            preB[b - 'a'][i + 1]++;
            preBad[i + 1] = preBad[i] + (a != b ? 1 : 0);
        }
        boolean[] res = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int a = queries[q][0];
            int b = queries[q][1];
            int c = n - 1 - queries[q][3]; // the second range, seen from the flipped half
            int d = n - 1 - queries[q][2];
            res[q] = check(a, b, c, d, m);
        }
        return res;
    }

    private boolean check(int a, int b, int c, int d, int m) {
        int lo = Math.min(a, c);
        int hi = Math.max(b, d);
        if (bad(0, lo - 1) > 0 || bad(hi + 1, m - 1) > 0) {
            return false; // a mismatch where nothing can be moved
        }
        if (b < c || d < a) { // the two ranges are apart
            int gapL = b < c ? b + 1 : d + 1;
            int gapR = b < c ? c - 1 : a - 1;
            return bad(gapL, gapR) == 0 && sameCounts(a, b) && sameCounts(c, d);
        }
        if (a <= c && d <= b) {
            return sameCounts(a, b); // the first range covers both
        }
        if (c <= a && b <= d) {
            return sameCounts(c, d); // the second range covers both
        }
        int[] left = new int[26];
        int[] right = new int[26];
        for (int k = 0; k < 26; k++) {
            if (a < c) { // a < c <= b < d
                left[k] = count(preA, k, a, b) - count(preB, k, a, c - 1); // A's spare letters for the overlap
                right[k] = count(preB, k, c, d) - count(preA, k, b + 1, d); // B's spare letters for the overlap
            } else { // c < a <= d < b
                left[k] = count(preB, k, c, d) - count(preA, k, c, a - 1);
                right[k] = count(preA, k, a, b) - count(preB, k, d + 1, b);
            }
            if (left[k] < 0 || right[k] < 0 || left[k] != right[k]) {
                return false;
            }
        }
        return true;
    }

    private int bad(int l, int r) {
        return l > r ? 0 : preBad[r + 1] - preBad[l];
    }

    private int count(int[][] pre, int k, int l, int r) {
        return l > r ? 0 : pre[k][r + 1] - pre[k][l];
    }

    private boolean sameCounts(int l, int r) {
        for (int k = 0; k < 26; k++) {
            if (count(preA, k, l, r) != count(preB, k, l, r)) {
                return false;
            }
        }
        return true;
    }
}
