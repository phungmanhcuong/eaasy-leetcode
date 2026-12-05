class Solution {
    private String ring;
    private String key;
    private Integer[][] memo;

    public int findRotateSteps(String ring, String key) {
        this.ring = ring;
        this.key = key;
        memo = new Integer[key.length()][ring.length()];
        return best(0, 0) + key.length();
    }

    /** Fewest rotation steps to spell key[k..] when ring position pos is at the top. */
    private int best(int k, int pos) {
        if (k == key.length()) {
            return 0;
        }
        if (memo[k][pos] != null) {
            return memo[k][pos];
        }
        int n = ring.length();
        int res = Integer.MAX_VALUE;
        for (int p = 0; p < n; p++) {
            if (ring.charAt(p) == key.charAt(k)) {
                int d = Math.abs(p - pos);
                res = Math.min(res, Math.min(d, n - d) + best(k + 1, p));
            }
        }
        memo[k][pos] = res;
        return res;
    }
}
