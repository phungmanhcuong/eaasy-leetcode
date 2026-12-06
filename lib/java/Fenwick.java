/** Point add and prefix sum in O(log n). Positions are 0-based. */
final class Fenwick {
    private final long[] t;

    Fenwick(int n) {
        t = new long[n + 1];
    }

    void add(int i, long delta) {
        for (i++; i < t.length; i += i & -i) {
            t[i] += delta; // every node that covers position i
        }
    }

    long prefix(int i) { // sum of positions 0..i
        long s = 0;
        for (i++; i > 0; i -= i & -i) {
            s += t[i];
        }
        return s;
    }

    long rangeSum(int l, int r) {
        return prefix(r) - prefix(l - 1);
    }
}
