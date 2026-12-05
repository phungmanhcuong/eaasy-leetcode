class Solution {
    public int minimumScore(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] suf = new int[m + 1]; // suf[j]: the latest place in s where t[j:] can start (-1 if never)
        suf[m] = n;
        int p = n - 1;
        for (int j = m - 1; j >= 0; j--) {
            while (p >= 0 && s.charAt(p) != t.charAt(j)) {
                p--;
            }
            suf[j] = p; // p is -1 when t[j:] does not fit at all
            if (p >= 0) {
                p--;
            }
        }
        int j = 0; // the first kept letter of the suffix part
        while (j < m && suf[j] < 0) {
            j++;
        }
        int best = j; // keep no prefix: remove t[0..j-1]
        int pos = 0; // the place in s just after matching t[:i]
        for (int i = 0; i < m; i++) {
            while (pos < n && s.charAt(pos) != t.charAt(i)) {
                pos++;
            }
            if (pos == n) {
                break; // t[:i + 1] does not fit any more
            }
            pos++; // t[:i + 1] matched; it ends before pos
            if (j <= i) {
                j = i + 1; // the suffix must start after the prefix
            }
            while (j < m && suf[j] < pos) {
                j++; // the suffix must start in s after the prefix ends
            }
            best = Math.min(best, j - (i + 1)); // removed t[i + 1 .. j - 1]
        }
        return Math.max(best, 0);
    }
}
