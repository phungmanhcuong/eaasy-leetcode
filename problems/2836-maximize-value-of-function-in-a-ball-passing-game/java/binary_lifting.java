class Solution {
    public long getMaxFunctionValue(List<Integer> receiver, long k) {
        int n = receiver.size();
        int levels = 64 - Long.numberOfLeadingZeros(k); // enough powers of two to write k
        int[][] next = new int[levels][n]; // next[j][i]: where the ball is after 2^j passes from i
        long[][] gain = new long[levels][n]; // gain[j][i]: sum of the ids it lands on in those passes
        for (int i = 0; i < n; i++) {
            next[0][i] = receiver.get(i);
            gain[0][i] = receiver.get(i);
        }
        for (int j = 1; j < levels; j++) {
            for (int i = 0; i < n; i++) {
                int mid = next[j - 1][i]; // two halves of 2^(j-1) passes each
                next[j][i] = next[j - 1][mid];
                gain[j][i] = gain[j - 1][i] + gain[j - 1][mid];
            }
        }
        long best = 0;
        for (int start = 0; start < n; start++) {
            long total = start; // the starting player counts too
            int at = start;
            for (int j = 0; j < levels; j++) {
                if ((k >> j & 1) == 1) { // use the 2^j jump for this bit of k
                    total += gain[j][at];
                    at = next[j][at];
                }
            }
            best = Math.max(best, total);
        }
        return best;
    }
}
