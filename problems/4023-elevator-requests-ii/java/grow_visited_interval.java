class Solution {
    public long elevatorRequests(int n, int start, int[] requests) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int r : requests) {
            set.add(r);
        }
        boolean startIsRequest = set.contains(start);
        set.add(start); // the start is a point too (worth nothing if it is not a request)
        int m = set.size();
        long[] p = new long[m];
        int s = 0;
        int idx = 0;
        for (int x : set) {
            if (x == start) {
                s = idx;
            }
            p[idx++] = x;
        }
        int total = requests.length;
        int[] weight = new int[m + 1]; // prefix counts of real requests
        for (int i = 0; i < m; i++) {
            weight[i + 1] = weight[i] + (p[i] != start || startIsRequest ? 1 : 0);
        }
        // atLeft[l] / atRight[l]: cheapest cost to finish when [l, l + len - 1] is served and we stand at its left / right end
        long[] atLeft = new long[m];
        long[] atRight = new long[m];
        for (int len = m; len >= 1; len--) {
            long[] nl = new long[m];
            long[] nr = new long[m];
            for (int l = 0; l + len <= m; l++) {
                int r = l + len - 1;
                if (l > s || r < s) {
                    continue; // the served floors must contain the start
                }
                long waiting = total - (weight[r + 1] - weight[l]);
                if (waiting == 0) {
                    continue; // nothing left: cost 0
                }
                long fromL = Long.MAX_VALUE;
                long fromR = Long.MAX_VALUE;
                if (l > 0) { // extend to the left: the new interval has length len + 1 and we stand at its left end
                    fromL = Math.min(fromL, (p[l] - p[l - 1]) * waiting + atLeft[l - 1]);
                    fromR = Math.min(fromR, (p[r] - p[l - 1]) * waiting + atLeft[l - 1]);
                }
                if (r < m - 1) { // extend to the right
                    fromL = Math.min(fromL, (p[r + 1] - p[l]) * waiting + atRight[l]);
                    fromR = Math.min(fromR, (p[r + 1] - p[r]) * waiting + atRight[l]);
                }
                nl[l] = fromL;
                nr[l] = fromR;
            }
            atLeft = nl;
            atRight = nr;
        }
        return atLeft[s]; // the interval [s, s]: both ends are the start
    }
}
