class Solution {
    public int findMinimumTime(List<Integer> strength, int k) {
        int n = strength.size();
        int[] best = new int[1 << n]; // best[mask]: least time to break the locks in mask
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] == Integer.MAX_VALUE) {
                continue;
            }
            int x = 1 + k * Integer.bitCount(mask); // energy gained per minute now
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0) {
                    int t = (strength.get(i) + x - 1) / x; // minutes to reach this strength
                    int next = mask | 1 << i;
                    best[next] = Math.min(best[next], best[mask] + t);
                }
            }
        }
        return best[(1 << n) - 1];
    }
}
