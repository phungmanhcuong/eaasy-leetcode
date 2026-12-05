class Solution {
    public int minArraySum(int[] nums, int k, int op1, int op2) {
        final int inf = Integer.MAX_VALUE / 2;
        int[][] best = new int[op1 + 1][op2 + 1]; // smallest sum using a halvings and b subtractions
        for (int[] row : best) {
            Arrays.fill(row, inf);
        }
        best[0][0] = 0;
        for (int x : nums) {
            int half = (x + 1) / 2;
            int sub = x >= k ? x - k : -1; // -1: not allowed
            int both = inf;
            if (half >= k) {
                both = Math.min(both, half - k); // halve first, then subtract
            }
            if (x >= k) {
                both = Math.min(both, (x - k + 1) / 2); // subtract first, then halve
            }
            int[][] next = new int[op1 + 1][op2 + 1];
            for (int[] row : next) {
                Arrays.fill(row, inf);
            }
            for (int a = 0; a <= op1; a++) {
                for (int b = 0; b <= op2; b++) {
                    int cur = best[a][b];
                    if (cur >= inf) {
                        continue;
                    }
                    next[a][b] = Math.min(next[a][b], cur + x); // leave it
                    if (a < op1) {
                        next[a + 1][b] = Math.min(next[a + 1][b], cur + half);
                    }
                    if (b < op2 && sub >= 0) {
                        next[a][b + 1] = Math.min(next[a][b + 1], cur + sub);
                    }
                    if (a < op1 && b < op2 && both < inf) {
                        next[a + 1][b + 1] = Math.min(next[a + 1][b + 1], cur + both);
                    }
                }
            }
            best = next;
        }
        int ans = inf;
        for (int[] row : best) {
            for (int v : row) {
                ans = Math.min(ans, v);
            }
        }
        return ans;
    }
}
