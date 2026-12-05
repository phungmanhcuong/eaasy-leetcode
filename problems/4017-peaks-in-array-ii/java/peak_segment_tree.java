class Solution {
    private int size;
    private long[] first;
    private long[] last;
    private long[] gapSum; // sum over peaks after the first of (k - previous peak)
    private long[] gapTimesK; // sum over the same peaks of (k - previous peak) * k
    private int[] nums;

    public long[] countOfPeaks(int[] nums, int[][] queries) {
        this.nums = nums;
        int n = nums.length;
        size = 1;
        while (size < n) {
            size *= 2;
        }
        first = new long[2 * size];
        last = new long[2 * size];
        gapSum = new long[2 * size];
        gapTimesK = new long[2 * size];
        Arrays.fill(first, -1);
        Arrays.fill(last, -1);
        for (int i = 1; i + 1 < n; i++) {
            setLeaf(i, isPeak(i));
        }
        List<Long> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 2) {
                nums[q[1]] = q[2];
                for (int k = q[1] - 1; k <= q[1] + 1; k++) { // only these can change
                    if (k >= 1 && k + 1 < n) {
                        setLeaf(k, isPeak(k));
                    }
                }
            } else {
                int l = q[1];
                int r = q[2];
                long[] node = query(l + 1, r - 1); // peaks strictly inside [l, r]
                if (node[0] < 0) {
                    res.add(0L);
                } else {
                    long f = node[0];
                    res.add((f - l) * (r - f) + r * node[2] - node[3]); // sum of (k - prev) * (r - k)
                }
            }
        }
        long[] out = new long[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private boolean isPeak(int k) {
        return nums[k] > nums[k - 1] && nums[k] > nums[k + 1];
    }

    private void setLeaf(int k, boolean peak) {
        int p = size + k;
        first[p] = last[p] = peak ? k : -1;
        gapSum[p] = gapTimesK[p] = 0;
        for (p /= 2; p >= 1; p /= 2) {
            long[] m = merge(node(2 * p), node(2 * p + 1));
            first[p] = m[0];
            last[p] = m[1];
            gapSum[p] = m[2];
            gapTimesK[p] = m[3];
        }
    }

    private long[] node(int p) {
        return new long[] {first[p], last[p], gapSum[p], gapTimesK[p]};
    }

    private long[] merge(long[] a, long[] b) { // a covers positions before b
        if (a[0] < 0) {
            return b;
        }
        if (b[0] < 0) {
            return a;
        }
        long gap = b[0] - a[1]; // b's first peak now has a's last peak before it
        return new long[] {a[0], b[1], a[2] + b[2] + gap, a[3] + b[3] + gap * b[0]};
    }

    private long[] query(int lo, int hi) {
        long[] left = {-1, -1, 0, 0};
        long[] right = {-1, -1, 0, 0};
        if (lo > hi) {
            return left;
        }
        lo += size;
        hi += size + 1;
        while (lo < hi) {
            if ((lo & 1) == 1) {
                left = merge(left, node(lo++));
            }
            if ((hi & 1) == 1) {
                right = merge(node(--hi), right);
            }
            lo /= 2;
            hi /= 2;
        }
        return merge(left, right);
    }
}
