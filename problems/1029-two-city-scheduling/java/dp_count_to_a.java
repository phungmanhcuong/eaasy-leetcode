class Solution {
    public int twoCitySchedCost(int[][] costs) {
        int n = costs.length / 2;
        final int inf = Integer.MAX_VALUE / 2;
        int[] best = new int[n + 1]; // best[a]: cheapest cost for the people seen so far with a of them sent to A
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int i = 0; i < costs.length; i++) {
            for (int a = Math.min(i + 1, n); a >= 0; a--) { // downwards: each person is used once
                int toB = i + 1 - a <= n ? best[a] + costs[i][1] : inf; // B must not exceed n either
                int toA = a > 0 ? best[a - 1] + costs[i][0] : inf;
                best[a] = Math.min(toA, toB);
            }
        }
        return best[n];
    }
}
