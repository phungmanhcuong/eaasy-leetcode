class Solution {
    public int minimumSubstringsInPartition(String s) {
        int n = s.length();
        int[] best = new int[n + 1]; // best[i]: fewest balanced pieces for s[0..i-1]
        for (int i = 1; i <= n; i++) {
            best[i] = Integer.MAX_VALUE;
            int[] count = new int[26];
            int distinct = 0;
            int top = 0;
            for (int j = i - 1; j >= 0; j--) { // the last piece is s[j..i-1]
                int c = s.charAt(j) - 'a';
                if (count[c]++ == 0) {
                    distinct++;
                }
                top = Math.max(top, count[c]);
                if (top * distinct == i - j) { // every letter appears equally often
                    best[i] = Math.min(best[i], best[j] + 1);
                }
            }
        }
        return best[n];
    }
}
