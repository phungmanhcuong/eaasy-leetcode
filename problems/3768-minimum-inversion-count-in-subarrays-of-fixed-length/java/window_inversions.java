class Solution {
    private int[] tree;
    private int size;

    public long minInversionCount(int[] nums, int k) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = lowerRank(sorted, nums[i]); // 1 + number of smaller values
        }
        size = n;
        tree = new int[n + 1];
        long inv = 0;
        long best = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (i >= k) { // first the left number leaves
                add(rank[i - k], -1);
                inv -= countUpTo(rank[i - k] - 1); // it was bigger than these smaller ones after it
            }
            int inWindow = Math.min(i, k - 1); // numbers in the window before adding nums[i]
            inv += inWindow - countUpTo(rank[i]); // window numbers bigger than the new one
            add(rank[i], 1);
            if (i >= k - 1) {
                best = Math.min(best, inv);
            }
        }
        return best;
    }

    private int lowerRank(int[] a, int v) { // 1 + number of values smaller than v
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
        return lo + 1;
    }

    private void add(int i, int d) {
        for (; i <= size; i += i & -i) {
            tree[i] += d;
        }
    }

    private int countUpTo(int i) {
        int s = 0;
        for (; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
