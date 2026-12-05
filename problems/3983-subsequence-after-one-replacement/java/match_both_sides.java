class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] pre = new int[n + 1]; // s[0 .. i - 1] fits inside t[0 .. pre[i] - 1] (m + 1 = does not fit)
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pre[i + 1] = j < m ? ++j : m + 1;
            if (j > m) {
                for (int r = i + 1; r <= n; r++) {
                    pre[r] = m + 1;
                }
                break;
            }
        }
        int[] suf = new int[n + 1]; // s[i ..] fits inside t[suf[i] ..] (-1 = does not fit)
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suf[i] = j >= 0 ? j-- : -1;
            if (suf[i] < 0) {
                for (int r = i; r >= 0; r--) {
                    suf[r] = -1;
                }
                break;
            }
        }
        if (pre[n] <= m) {
            return true; // already a subsequence
        }
        for (int i = 0; i < n; i++) { // replace s[i]: needs one free letter of t between the two parts
            if (pre[i] <= m && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}
