class BookMyShow {
    private final int n;
    private final int m;
    private final long[] maxFree; // the most free seats in one row of the range
    private final long[] sumFree; // free seats in the whole range
    private int firstOpen = 0; // rows before this one are full

    public BookMyShow(int n, int m) {
        this.n = n;
        this.m = m;
        maxFree = new long[4 * n];
        sumFree = new long[4 * n];
        build(1, 0, n - 1);
    }

    public int[] gather(int k, int maxRow) {
        int row = firstFit(1, 0, n - 1, k, maxRow);
        if (row < 0) {
            return new int[0];
        }
        int seat = (int) (m - free(row)); // seats are taken from the left
        set(1, 0, n - 1, row, free(row) - k);
        return new int[] {row, seat};
    }

    public boolean scatter(int k, int maxRow) {
        if (sum(1, 0, n - 1, maxRow) < k) {
            return false; // not enough free seats in rows 0..maxRow
        }
        long left = k;
        while (left > 0) { // fill rows from the earliest one that still has room
            long f = free(firstOpen);
            long take = Math.min(f, left);
            set(1, 0, n - 1, firstOpen, f - take);
            left -= take;
            if (f == take) {
                firstOpen++;
            }
        }
        return true;
    }

    private void build(int node, int lo, int hi) {
        if (lo == hi) {
            maxFree[node] = sumFree[node] = m;
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid);
        build(2 * node + 1, mid + 1, hi);
        maxFree[node] = Math.max(maxFree[2 * node], maxFree[2 * node + 1]);
        sumFree[node] = sumFree[2 * node] + sumFree[2 * node + 1];
    }

    private void set(int node, int lo, int hi, int row, long value) {
        if (lo == hi) {
            maxFree[node] = sumFree[node] = value;
            return;
        }
        int mid = (lo + hi) / 2;
        if (row <= mid) {
            set(2 * node, lo, mid, row, value);
        } else {
            set(2 * node + 1, mid + 1, hi, row, value);
        }
        maxFree[node] = Math.max(maxFree[2 * node], maxFree[2 * node + 1]);
        sumFree[node] = sumFree[2 * node] + sumFree[2 * node + 1];
    }

    private long free(int row) {
        return sum(1, 0, n - 1, row) - (row > 0 ? sum(1, 0, n - 1, row - 1) : 0);
    }

    /** Free seats in rows 0..last. */
    private long sum(int node, int lo, int hi, int last) {
        if (lo > last) {
            return 0;
        }
        if (hi <= last) {
            return sumFree[node];
        }
        int mid = (lo + hi) / 2;
        return sum(2 * node, lo, mid, last) + sum(2 * node + 1, mid + 1, hi, last);
    }

    /** The first row <= maxRow with at least k free seats, or -1. */
    private int firstFit(int node, int lo, int hi, int k, int maxRow) {
        if (lo > maxRow || maxFree[node] < k) {
            return -1; // no row here is good enough
        }
        if (lo == hi) {
            return lo;
        }
        int mid = (lo + hi) / 2;
        int found = firstFit(2 * node, lo, mid, k, maxRow); // prefer the earlier row
        return found >= 0 ? found : firstFit(2 * node + 1, mid + 1, hi, k, maxRow);
    }
}
