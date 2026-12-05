class Solution {
    public long minMergeCost(int[][] lists) {
        int k = lists.length;
        int full = (1 << k) - 1;
        long[] len = new long[1 << k];
        long[] med = new long[1 << k]; // median of all lists in the set merged together
        for (int s = 1; s <= full; s++) {
            List<Integer> all = new ArrayList<>();
            for (int i = 0; i < k; i++) {
                if ((s >> i & 1) == 1) {
                    for (int x : lists[i]) {
                        all.add(x);
                    }
                }
            }
            Collections.sort(all);
            len[s] = all.size();
            med[s] = all.get((all.size() - 1) / 2); // the left middle
        }
        long[] best = new long[1 << k]; // cheapest way to merge the lists in the set into one
        for (int s = 1; s <= full; s++) {
            if (Integer.bitCount(s) == 1) {
                continue; // a single list costs nothing
            }
            best[s] = Long.MAX_VALUE;
            for (int a = (s - 1) & s; a > 0; a = (a - 1) & s) {
                int b = s ^ a;
                if (a < b) {
                    continue; // each split once
                }
                long cost = best[a] + best[b] + len[a] + len[b] + Math.abs(med[a] - med[b]);
                best[s] = Math.min(best[s], cost);
            }
        }
        return best[full];
    }
}
