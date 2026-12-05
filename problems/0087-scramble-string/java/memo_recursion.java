class Solution {
    private String a;
    private String b;
    private Boolean[][][] memo;

    public boolean isScramble(String s1, String s2) {
        a = s1;
        b = s2;
        int n = s1.length();
        memo = new Boolean[n][n][n + 1];
        return scramble(0, 0, n);
    }

    /** Is b[j..j+len) a scramble of a[i..i+len)? */
    private boolean scramble(int i, int j, int len) {
        if (memo[i][j][len] != null) {
            return memo[i][j][len];
        }
        boolean res = false;
        if (a.regionMatches(i, b, j, len)) {
            res = true;
        } else if (sameLetters(i, j, len)) {
            for (int k = 1; k < len && !res; k++) {
                // split a's part after k letters; the two pieces stay in order, or are swapped
                res = (scramble(i, j, k) && scramble(i + k, j + k, len - k))
                        || (scramble(i, j + len - k, k) && scramble(i + k, j, len - k));
            }
        }
        memo[i][j][len] = res;
        return res;
    }

    private boolean sameLetters(int i, int j, int len) {
        int[] count = new int[26];
        for (int k = 0; k < len; k++) {
            count[a.charAt(i + k) - 'a']++;
            count[b.charAt(j + k) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
