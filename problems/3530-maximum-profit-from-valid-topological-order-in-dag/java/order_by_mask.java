class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n]; // need[v]: nodes that must come before v
        for (int[] e : edges) {
            need[e[1]] |= 1 << e[0];
        }
        int[] best = new int[1 << n];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] < 0) {
                continue; // not a valid start of an order
            }
            int pos = Integer.bitCount(mask) + 1; // the next place in the order
            for (int v = 0; v < n; v++) {
                if ((mask >> v & 1) == 0 && (need[v] & mask) == need[v]) {
                    int next = mask | 1 << v;
                    best[next] = Math.max(best[next], best[mask] + score[v] * pos);
                }
            }
        }
        return best[(1 << n) - 1];
    }
}
