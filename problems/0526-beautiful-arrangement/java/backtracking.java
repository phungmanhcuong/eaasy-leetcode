class Solution {
    private int n;
    private boolean[] used;

    public int countArrangement(int n) {
        this.n = n;
        used = new boolean[n + 1];
        return fill(n);
    }

    /** Number of ways to fill positions pos, pos - 1, ..., 1 with the numbers not used yet. */
    private int fill(int pos) {
        if (pos == 0) {
            return 1;
        }
        int ways = 0;
        for (int x = 1; x <= n; x++) {
            if (!used[x] && (x % pos == 0 || pos % x == 0)) {
                used[x] = true;
                ways += fill(pos - 1);
                used[x] = false;
            }
        }
        return ways;
    }
}
