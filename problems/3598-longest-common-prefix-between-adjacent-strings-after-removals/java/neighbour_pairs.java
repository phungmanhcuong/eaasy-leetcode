class Solution {
    public int[] longestCommonPrefix(String[] words) {
        int n = words.length;
        int[] res = new int[n];
        if (n < 3) {
            return res; // at most one word is left
        }
        int[] pair = new int[n - 1]; // pair[j]: common prefix of words j and j + 1
        for (int j = 0; j + 1 < n; j++) {
            pair[j] = lcp(words[j], words[j + 1]);
        }
        int[] pre = new int[n]; // pre[j]: max of pair[0 .. j-1]
        for (int j = 0; j + 1 < n; j++) {
            pre[j + 1] = Math.max(pre[j], pair[j]);
        }
        int[] suf = new int[n + 1]; // suf[j]: max of pair[j ..]
        for (int j = n - 2; j >= 0; j--) {
            suf[j] = Math.max(suf[j + 1], pair[j]);
        }
        for (int i = 0; i < n; i++) {
            int best = 0;
            if (i - 1 >= 1) {
                best = Math.max(best, pre[i - 1]); // pairs ending before word i - 1
            }
            if (i + 1 <= n - 2) {
                best = Math.max(best, suf[i + 1]); // pairs starting after word i
            }
            if (i > 0 && i < n - 1) {
                best = Math.max(best, lcp(words[i - 1], words[i + 1])); // the new pair
            }
            res[i] = best;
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
}
