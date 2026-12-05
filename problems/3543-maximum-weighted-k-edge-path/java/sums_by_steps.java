class Solution {
    public int maxWeight(int n, int[][] edges, int k, int t) {
        int words = (t + 63) / 64;
        long[][] cur = new long[n][words]; // cur[v]: bit s set = some path of j edges ending at v weighs s
        for (int v = 0; v < n; v++) {
            cur[v][0] = 1L; // 0 edges, weight 0
        }
        for (int j = 0; j < k; j++) {
            long[][] next = new long[n][words];
            for (int[] e : edges) {
                shiftOr(cur[e[0]], e[2], next[e[1]], t); // extend by this edge
            }
            cur = next;
        }
        for (int s = t - 1; s >= 0; s--) { // the heaviest weight below t
            for (int v = 0; v < n; v++) {
                if ((cur[v][s >> 6] >> (s & 63) & 1) == 1) {
                    return s;
                }
            }
        }
        return -1;
    }

    /** to |= from shifted up by w, keeping only weights below t. */
    private void shiftOr(long[] from, int w, long[] to, int t) {
        int words = to.length;
        int ws = w >> 6;
        int bs = w & 63;
        for (int i = words - 1; i >= ws; i--) {
            long v = from[i - ws] << bs;
            if (bs != 0 && i - ws - 1 >= 0) {
                v |= from[i - ws - 1] >>> (64 - bs);
            }
            to[i] |= v;
        }
        int extra = words * 64 - t; // clear bits at t and above
        if (extra > 0) {
            to[words - 1] &= -1L >>> extra;
        }
    }
}
