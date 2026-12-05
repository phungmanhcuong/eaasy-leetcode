class Solution {
    private static final long M1 = 1_000_000_007;
    private static final long M2 = 998_244_353;
    private static final long B1 = 100_003;
    private static final long B2 = 100_019;

    public int longestCommonSubpath(int n, int[][] paths) {
        int lo = 0;
        int hi = Integer.MAX_VALUE;
        for (int[] p : paths) {
            hi = Math.min(hi, p.length);
        }
        while (lo < hi) { // the longest length that all paths share
            int mid = (lo + hi + 1) / 2;
            if (shared(paths, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Is there a window of length len that appears in every path? (two hashes make mistakes unlikely) */
    private boolean shared(int[][] paths, int len) {
        Set<Long> common = null;
        long pow1 = 1;
        long pow2 = 1;
        for (int i = 0; i < len; i++) {
            pow1 = pow1 * B1 % M1;
            pow2 = pow2 * B2 % M2;
        }
        for (int[] p : paths) {
            Set<Long> here = new HashSet<>();
            long h1 = 0;
            long h2 = 0;
            for (int i = 0; i < p.length; i++) {
                h1 = (h1 * B1 + p[i] + 1) % M1; // add the new city
                h2 = (h2 * B2 + p[i] + 1) % M2;
                if (i >= len) { // remove the city that left the window
                    h1 = ((h1 - (p[i - len] + 1) * pow1) % M1 + M1) % M1;
                    h2 = ((h2 - (p[i - len] + 1) * pow2) % M2 + M2) % M2;
                }
                if (i >= len - 1) {
                    long key = h1 * M2 + h2;
                    if (common == null || common.contains(key)) {
                        here.add(key);
                    }
                }
            }
            common = here; // keep only windows seen in every path so far
            if (common.isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
