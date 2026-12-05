class Solution {
    public int maxCapacity(int[] costs, int[] capacity, int budget) {
        int n = costs.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> Integer.compare(costs[a], costs[b]));
        int[] c = new int[n];
        int[] prefBest = new int[n]; // best capacity among sorted positions 0 .. i
        for (int i = 0; i < n; i++) {
            c[i] = costs[idx[i]];
            prefBest[i] = Math.max(i > 0 ? prefBest[i - 1] : 0, capacity[idx[i]]);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            if (c[i] >= budget) {
                break; // too expensive even alone (and so is everything after)
            }
            int cap = capacity[idx[i]];
            best = Math.max(best, cap); // alone
            int limit = budget - c[i]; // the partner must cost less than this
            int lo = 0;
            int hi = i; // only earlier positions, so no machine is used twice
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (c[mid] < limit) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo > 0) {
                best = Math.max(best, cap + prefBest[lo - 1]); // the best affordable earlier partner
            }
        }
        return best;
    }
}
