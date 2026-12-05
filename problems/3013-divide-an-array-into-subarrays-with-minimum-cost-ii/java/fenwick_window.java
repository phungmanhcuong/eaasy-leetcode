class Solution {
    private long[] cnt; // Fenwick tree: how many window numbers have each value rank
    private long[] sum; // Fenwick tree: their total
    private int size;

    public long minimumCost(int[] nums, int k, int dist) {
        int n = nums.length;
        int[] vals = Arrays.copyOfRange(nums, 1, n);
        Arrays.sort(vals); // value ranks for the Fenwick trees
        size = vals.length;
        cnt = new long[size + 1];
        sum = new long[size + 1];
        long best = Long.MAX_VALUE;
        for (int r = 1; r < n; r++) {
            change(vals, nums[r], 1); // index r enters the window
            int out = r - dist - 1;
            if (out >= 1) {
                change(vals, nums[out], -1); // too far from r: it leaves
            }
            if (r >= k - 1) { // the window holds at least k - 1 numbers
                best = Math.min(best, smallestSum(vals, k - 1));
            }
        }
        return nums[0] + best;
    }

    private void change(int[] vals, int v, int delta) {
        int i = lowerBound(vals, v) + 1;
        for (; i <= size; i += i & -i) {
            cnt[i] += delta;
            sum[i] += (long) delta * v;
        }
    }

    /** Sum of the t smallest numbers in the window. */
    private long smallestSum(int[] vals, int t) {
        int pos = 0;
        long total = 0;
        long left = t;
        for (int step = Integer.highestOneBit(size); step > 0; step >>= 1) {
            if (pos + step <= size && cnt[pos + step] < left) { // take this whole block
                pos += step;
                left -= cnt[pos];
                total += sum[pos];
            }
        }
        return total + left * vals[pos]; // the rest are copies of the next value
    }

    private int lowerBound(int[] a, int v) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
