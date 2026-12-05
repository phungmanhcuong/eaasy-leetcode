class Solution {
    public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        int[] res = new int[n];
        if (n - 1 < k) {
            return res; // fewer than k words are left
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> words[a].compareTo(words[b]));
        String[] s = new String[n];
        for (int i = 0; i < n; i++) {
            s[i] = words[order[i]];
        }
        int[] w = new int[n - k + 1]; // w[j]: common prefix of sorted words j .. j+k-1
        for (int j = 0; j + k - 1 < n; j++) {
            w[j] = lcp(s[j], s[j + k - 1]);
        }
        int[] v = new int[Math.max(0, n - k)]; // v[j]: common prefix of j .. j+k (k + 1 words)
        for (int j = 0; j + k < n; j++) {
            v[j] = lcp(s[j], s[j + k]);
        }
        int[] pre = new int[w.length + 1]; // pre[j]: max of w[0 .. j-1]
        for (int j = 0; j < w.length; j++) {
            pre[j + 1] = Math.max(pre[j], w[j]);
        }
        int[] suf = new int[w.length + 1]; // suf[j]: max of w[j ..]
        for (int j = w.length - 1; j >= 0; j--) {
            suf[j] = Math.max(suf[j + 1], w[j]);
        }
        int[][] table = sparse(v);
        for (int p = 0; p < n; p++) { // remove the word at sorted position p
            int best = 0;
            int left = p - k + 1; // windows ending before p: start <= p - k
            if (left > 0) {
                best = Math.max(best, pre[Math.min(left, w.length)]);
            }
            if (p + 1 < w.length) { // windows starting after p
                best = Math.max(best, suf[p + 1]);
            }
            int lo = Math.max(0, p - k + 1); // windows of k + 1 with p strictly inside
            int hi = Math.min(p - 1, v.length - 1);
            if (lo <= hi) {
                best = Math.max(best, query(table, lo, hi));
            }
            res[order[p]] = best;
        }
        return res;
    }

    private int lcp(String a, String b) {
        int i = 0;
        while (i < a.length() && i < b.length() && a.charAt(i) == b.charAt(i)) {
            i++;
        }
        return i;
    }

    private int[][] sparse(int[] a) {
        int n = a.length;
        int levels = 1;
        while ((1 << levels) <= Math.max(1, n)) {
            levels++;
        }
        int[][] t = new int[levels][];
        t[0] = a.clone();
        for (int l = 1; l < levels; l++) {
            int len = n - (1 << l) + 1;
            t[l] = new int[Math.max(0, len)];
            for (int i = 0; i < len; i++) {
                t[l][i] = Math.max(t[l - 1][i], t[l - 1][i + (1 << (l - 1))]);
            }
        }
        return t;
    }

    private int query(int[][] t, int lo, int hi) {
        int l = 31 - Integer.numberOfLeadingZeros(hi - lo + 1);
        return Math.max(t[l][lo], t[l][hi - (1 << l) + 1]);
    }
}
