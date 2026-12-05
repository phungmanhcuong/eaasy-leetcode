class Solution {
    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {
        int n = nums.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        int len = 0;
        order[len++] = 0;
        seen[0] = true;
        for (int i = 0; i < len; i++) {
            for (int u : adj.get(order[i])) {
                if (!seen[u]) {
                    seen[u] = true;
                    parent[u] = order[i];
                    order[len++] = u;
                }
            }
        }
        // best[v][d][s]: best sum of v's subtree, d = distance to nearest flipped ancestor (capped at k), s = 1 if flipped
        long[][][] best = new long[n][k + 1][2];
        long[][][] childSum = new long[n][k + 1][2]; // sums of the children's values for each state
        for (int idx = n - 1; idx >= 0; idx--) { // children before parents
            int v = order[idx];
            for (int d = 1; d <= k; d++) {
                for (int s = 0; s < 2; s++) {
                    long sign = s == 0 ? 1 : -1;
                    int keepD = Math.min(d + 1, k);
                    long keep = sign * nums[v] + childSum[v][keepD][s]; // leave v as it is
                    long res = keep;
                    if (d == k) { // far enough: v may be flipped
                        long flip = -sign * nums[v] + childSum[v][1][1 - s];
                        res = Math.max(res, flip);
                    }
                    best[v][d][s] = res;
                }
            }
            int p = parent[v];
            if (p != -1) {
                for (int d = 1; d <= k; d++) {
                    for (int s = 0; s < 2; s++) {
                        childSum[p][d][s] += best[v][d][s];
                    }
                }
            }
        }
        return best[0][k][0]; // the root has no flipped ancestor
    }
}
