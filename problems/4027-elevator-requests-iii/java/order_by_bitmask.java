class Solution {
    public long elevatorRequests(int n, int start, int[][] requests) {
        int r = requests.length;
        long[][] earliest = new long[1 << r][r]; // all requests in mask done, standing at `last`'s floor
        for (long[] row : earliest) {
            Arrays.fill(row, Long.MAX_VALUE);
        }
        for (int j = 0; j < r; j++) {
            earliest[1 << j][j] = Math.max(Math.abs((long) start - requests[j][1]), requests[j][0]);
        }
        for (int mask = 1; mask < 1 << r; mask++) {
            for (int last = 0; last < r; last++) {
                long t = earliest[mask][last];
                if (t == Long.MAX_VALUE) {
                    continue;
                }
                for (int j = 0; j < r; j++) {
                    if ((mask >> j & 1) == 1) {
                        continue;
                    }
                    long arrive = t + Math.abs((long) requests[last][1] - requests[j][1]);
                    long done = Math.max(arrive, requests[j][0]); // wait there if it has not arrived yet
                    int next = mask | 1 << j;
                    earliest[next][j] = Math.min(earliest[next][j], done);
                }
            }
        }
        long best = Long.MAX_VALUE;
        for (long t : earliest[(1 << r) - 1]) {
            best = Math.min(best, t);
        }
        return best;
    }
}
