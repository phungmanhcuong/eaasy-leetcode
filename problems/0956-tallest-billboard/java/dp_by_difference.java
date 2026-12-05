class Solution {
    public int tallestBillboard(int[] rods) {
        int total = 0;
        for (int r : rods) {
            total += r;
        }
        // best[d]: largest height of the SHORTER support over all ways to reach a height difference of d
        int[] best = new int[total + 1];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int r : rods) {
            int[] next = best.clone(); // the rod is left out
            for (int d = 0; d + r <= total; d++) {
                if (best[d] < 0) {
                    continue;
                }
                next[d + r] = Math.max(next[d + r], best[d]); // welded onto the taller support
                int nd = Math.abs(d - r);
                next[nd] = Math.max(next[nd], best[d] + Math.min(d, r)); // welded onto the shorter support
            }
            best = next;
        }
        return best[0];
    }
}
