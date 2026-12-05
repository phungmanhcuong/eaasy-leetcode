class Solution {
    private int[] demand;
    private int[] prefix;
    private int total;
    private Map<Long, int[]> memo;

    public int minMaxWaitingTime(int[] demand, int[] fuel) {
        this.demand = demand;
        int n = demand.length;
        prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + demand[i];
        }
        total = fuel[0] + fuel[1];
        memo = new HashMap<>();
        int[] res = go(0, fuel[0], 0, 0);
        return res[0] == 0 ? -1 : res[1];
    }

    /** {cars served from here on, smallest possible worst wait among them}. */
    private int[] go(int i, int f0, int busy0, int busy1) {
        if (i == demand.length) {
            return new int[] {0, 0};
        }
        long key = (((long) i * 64 + f0) * 32 + busy0) * 32 + busy1;
        int[] cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int f1 = total - prefix[i] - f0; // the fuel used so far came from the two dispensers
        int d = demand[i];
        int[] best = {0, 0}; // no dispenser has enough fuel: the process stops
        for (int j = 0; j < 2; j++) {
            if ((j == 0 ? f0 : f1) < d) {
                continue;
            }
            int wait = j == 0 ? busy0 : busy1; // wait until the chosen dispenser is free
            int other = Math.max(0, (j == 0 ? busy1 : busy0) - wait);
            int[] rest = j == 0 ? go(i + 1, f0 - d, d, other) : go(i + 1, f0, other, d);
            int[] cand = {rest[0] + 1, Math.max(wait, rest[1])};
            if (cand[0] > best[0] || (cand[0] == best[0] && cand[1] < best[1])) {
                best = cand; // more cars, then a smaller worst wait
            }
        }
        memo.put(key, best);
        return best;
    }
}
