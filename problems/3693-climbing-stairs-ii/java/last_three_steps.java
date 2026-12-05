class Solution {
    public int climbStairs(int n, int[] costs) {
        long[] best = new long[n + 1]; // best[i]: cheapest way to stand on step i
        for (int i = 1; i <= n; i++) {
            best[i] = Long.MAX_VALUE;
            for (int jump = 1; jump <= 3 && jump <= i; jump++) {
                best[i] = Math.min(best[i], best[i - jump] + costs[i - 1] + (long) jump * jump);
            }
        }
        return (int) best[n];
    }
}
