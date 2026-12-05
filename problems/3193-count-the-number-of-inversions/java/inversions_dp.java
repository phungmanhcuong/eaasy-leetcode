class Solution {
    public int numberOfPermutations(int n, int[][] requirements) {
        final long mod = 1_000_000_007;
        int[] need = new int[n]; // required inversion count for each prefix end, -1 = none
        Arrays.fill(need, -1);
        int top = 0;
        for (int[] r : requirements) {
            need[r[0]] = r[1];
            top = Math.max(top, r[1]);
        }
        long[] ways = new long[top + 1]; // ways[j]: prefix orders with j inversions
        ways[0] = 1;
        for (int i = 0; i < n; i++) {
            long[] next = new long[top + 1];
            if (i == 0) {
                next[0] = 1;
            } else {
                for (int j = 0; j <= top; j++) {
                    for (int add = 0; add <= i && add <= j; add++) { // the new element is smaller than `add` earlier ones
                        next[j] = (next[j] + ways[j - add]) % mod;
                    }
                }
            }
            if (need[i] != -1) { // keep only the required count
                long keep = next[need[i]];
                Arrays.fill(next, 0);
                next[need[i]] = keep;
            }
            ways = next;
        }
        return (int) ways[need[n - 1]];
    }
}
