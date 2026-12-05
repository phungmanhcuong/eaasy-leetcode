class Solution {
    private int[] tree;

    public long maxRectangleArea(int[] xCoord, int[] yCoord) {
        int n = xCoord.length;
        int[] ys = yCoord.clone();
        Arrays.sort(ys); // y ranks for the Fenwick tree
        tree = new int[n + 1];
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> xCoord[a] != xCoord[b] ? Integer.compare(xCoord[a], xCoord[b])
                : Integer.compare(yCoord[a], yCoord[b]));
        Map<Long, long[]> seen = new HashMap<>(); // (y1, y2) -> {column x, points in [y1, y2] up to that column}
        long best = -1;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && xCoord[order[j]] == xCoord[order[i]]) {
                j++; // one column
            }
            int x = xCoord[order[i]];
            for (int t = i; t + 1 < j; t++) { // neighbouring points in this column
                int y1 = yCoord[order[t]];
                int y2 = yCoord[order[t + 1]];
                long[] left = seen.get(key(y1, y2));
                if (left != null && countIn(ys, y1, y2) == left[1]) { // nothing new in [y1, y2] since then
                    best = Math.max(best, (x - left[0]) * (long) (y2 - y1));
                }
            }
            for (int t = i; t < j; t++) {
                add(rank(ys, yCoord[order[t]]));
            }
            for (int t = i; t + 1 < j; t++) { // remember this column for later columns
                int y1 = yCoord[order[t]];
                int y2 = yCoord[order[t + 1]];
                seen.put(key(y1, y2), new long[] {x, countIn(ys, y1, y2)});
            }
            i = j;
        }
        return best;
    }

    private long key(int y1, int y2) {
        return (long) y1 * 200_000_000L + y2;
    }

    private int rank(int[] ys, int y) { // 1-based position of y among the sorted y values
        int lo = 0;
        int hi = ys.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (ys[mid] < y) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo + 1;
    }

    private void add(int i) {
        for (; i < tree.length; i += i & -i) {
            tree[i]++;
        }
    }

    private int prefix(int i) {
        int s = 0;
        for (; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }

    /** Points added so far with y in [y1, y2]. */
    private long countIn(int[] ys, int y1, int y2) {
        return prefix(rank(ys, y2 + 1) - 1) - prefix(rank(ys, y1) - 1);
    }
}
