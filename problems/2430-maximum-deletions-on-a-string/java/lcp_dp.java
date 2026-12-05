class Solution {
    public int deleteString(String s) {
        int n = s.length();
        int[] most = new int[n + 1]; // most[i]: the most operations to delete s[i:]
        int[] next = new int[n + 1]; // common prefix lengths of s[i+1:] with each s[j:] (the row below)
        int[] cur = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                cur[j] = s.charAt(i) == s.charAt(j) ? next[j + 1] + 1 : 0; // common prefix of s[i:] and s[j:]
            }
            most[i] = 1; // delete everything at once
            for (int len = 1; i + 2 * len <= n; len++) {
                if (cur[i + len] >= len) { // the first len letters repeat right after
                    most[i] = Math.max(most[i], 1 + most[i + len]);
                }
            }
            int[] t = next;
            next = cur;
            cur = t;
        }
        return most[0];
    }
}
