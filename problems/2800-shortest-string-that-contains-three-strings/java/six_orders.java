class Solution {
    public String minimumString(String a, String b, String c) {
        String[] s = {a, b, c};
        int[][] orders = {{0, 1, 2}, {0, 2, 1}, {1, 0, 2}, {1, 2, 0}, {2, 0, 1}, {2, 1, 0}};
        String best = null;
        for (int[] o : orders) {
            String joined = merge(merge(s[o[0]], s[o[1]]), s[o[2]]);
            if (best == null || joined.length() < best.length()
                    || (joined.length() == best.length() && joined.compareTo(best) < 0)) {
                best = joined; // shorter first, then alphabetically smaller
            }
        }
        return best;
    }

    /** The shortest string that starts with x and contains y, putting y as far left as possible at the end. */
    private String merge(String x, String y) {
        if (x.contains(y)) {
            return x;
        }
        for (int k = Math.min(x.length(), y.length()); k >= 0; k--) {
            if (x.endsWith(y.substring(0, k))) {
                return x + y.substring(k); // overlap the longest possible part
            }
        }
        return x + y;
    }
}
