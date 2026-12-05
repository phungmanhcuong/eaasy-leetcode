class MKAverage {
    private static final int MAX = 100_001; // values are at most 10^5
    private final int m;
    private final int k;
    private final Deque<Integer> window = new ArrayDeque<>();
    private final long[] cnt = new long[MAX + 1]; // Fenwick tree: how many of each value are in the window
    private final long[] sum = new long[MAX + 1]; // Fenwick tree: their total

    public MKAverage(int m, int k) {
        this.m = m;
        this.k = k;
    }

    public void addElement(int num) {
        window.addLast(num);
        update(num, 1);
        if (window.size() > m) {
            update(window.pollFirst(), -1); // keep only the last m numbers
        }
    }

    public int calculateMKAverage() {
        if (window.size() < m) {
            return -1;
        }
        long middle = smallestSum(m - k) - smallestSum(k); // drop the k smallest and the k largest
        return (int) (middle / (m - 2 * k));
    }

    private void update(int value, int delta) {
        for (int i = value; i <= MAX; i += i & -i) {
            cnt[i] += delta;
            sum[i] += (long) delta * value;
        }
    }

    /** Sum of the t smallest numbers in the window. */
    private long smallestSum(int t) {
        int pos = 0;
        long taken = 0;
        long total = 0;
        for (int step = Integer.highestOneBit(MAX); step > 0; step >>= 1) { // walk down the tree
            int next = pos + step;
            if (next <= MAX && taken + cnt[next] < t) { // all values up to `next` fit
                pos = next;
                taken += cnt[next];
                total += sum[next];
            }
        }
        return total + (t - taken) * (pos + 1); // the rest are copies of the next value, pos + 1
    }
}
