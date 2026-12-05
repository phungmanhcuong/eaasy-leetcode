class Solution {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;
        long[] prefix = new long[n];
        prefix[0] = stones[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + stones[i];
        }
        // best: the best (mover - other) when the next move may take up to any index from i on
        long best = prefix[n - 1]; // taking everything
        for (int i = n - 2; i >= 1; i--) {
            best = Math.max(best, prefix[i] - best); // take up to i, then the opponent plays on
        }
        return (int) best;
    }
}
