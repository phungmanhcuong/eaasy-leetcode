class Solution {
    public long minCost(int n, int[][] cost) {
        final long inf = Long.MAX_VALUE / 4;
        long[][] best = new long[3][3]; // best[a][b]: least cost so far, last pair painted (a, b)
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                best[a][b] = a == b ? inf : cost[0][a] + cost[n - 1][b];
            }
        }
        for (int i = 1; i < n / 2; i++) {
            long[][] next = new long[3][3];
            for (int a = 0; a < 3; a++) {
                for (int b = 0; b < 3; b++) {
                    next[a][b] = inf;
                    if (a == b) {
                        continue; // the two houses of a pair differ
                    }
                    for (int pa = 0; pa < 3; pa++) {
                        for (int pb = 0; pb < 3; pb++) {
                            if (pa != a && pb != b) { // neighbours differ too
                                next[a][b] = Math.min(next[a][b], best[pa][pb]);
                            }
                        }
                    }
                    next[a][b] += cost[i][a] + cost[n - 1 - i][b];
                }
            }
            best = next;
        }
        long answer = inf;
        for (long[] row : best) {
            for (long v : row) {
                answer = Math.min(answer, v);
            }
        }
        return answer;
    }
}
