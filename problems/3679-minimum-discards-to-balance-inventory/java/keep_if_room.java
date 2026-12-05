class Solution {
    public int minArrivalsToDiscard(int[] arrivals, int w, int m) {
        int n = arrivals.length;
        boolean[] kept = new boolean[n];
        Map<Integer, Integer> inWindow = new HashMap<>(); // kept items per type in the last w days
        int discarded = 0;
        for (int i = 0; i < n; i++) {
            if (i - w >= 0 && kept[i - w]) {
                inWindow.merge(arrivals[i - w], -1, Integer::sum); // that day left the window
            }
            if (inWindow.getOrDefault(arrivals[i], 0) < m) {
                kept[i] = true;
                inWindow.merge(arrivals[i], 1, Integer::sum);
            } else {
                discarded++; // no room for this type
            }
        }
        return discarded;
    }
}
