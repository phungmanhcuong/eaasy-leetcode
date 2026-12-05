class Solution {
    private static final long MOD1 = 1_000_000_007L;
    private static final long MOD2 = 998_244_353L;
    private static final long BASE = 131;

    public String longestDupSubstring(String s) {
        int lo = 0; // a duplicate of this length exists (the empty string)
        int hi = s.length() - 1;
        int bestStart = 0;
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            int start = duplicateOfLength(s, mid);
            if (start >= 0) {
                lo = mid; // if a length works, every shorter length works too
                bestStart = start;
            } else {
                hi = mid - 1;
            }
        }
        return s.substring(bestStart, bestStart + lo);
    }

    /** Start of some substring of the given length that occurs twice, or -1. */
    private int duplicateOfLength(String s, int len) {
        long h1 = 0;
        long h2 = 0;
        long top1 = 1; // BASE^(len - 1): the weight of the character that leaves the window
        long top2 = 1;
        for (int i = 0; i < len; i++) {
            h1 = (h1 * BASE + s.charAt(i)) % MOD1;
            h2 = (h2 * BASE + s.charAt(i)) % MOD2;
            if (i > 0) {
                top1 = top1 * BASE % MOD1;
                top2 = top2 * BASE % MOD2;
            }
        }
        Map<Long, Integer> seen = new HashMap<>(); // combined hash -> a start with that hash
        seen.put(h1 * MOD2 + h2, 0);
        for (int start = 1; start + len <= s.length(); start++) {
            char out = s.charAt(start - 1);
            char in = s.charAt(start + len - 1);
            h1 = ((h1 - out * top1 % MOD1 + MOD1) * BASE + in) % MOD1;
            h2 = ((h2 - out * top2 % MOD2 + MOD2) * BASE + in) % MOD2;
            long key = h1 * MOD2 + h2;
            Integer earlier = seen.get(key);
            if (earlier != null && s.regionMatches(earlier, s, start, len)) {
                return start; // equal hashes confirmed by a direct comparison
            }
            seen.putIfAbsent(key, start);
        }
        return -1;
    }
}
