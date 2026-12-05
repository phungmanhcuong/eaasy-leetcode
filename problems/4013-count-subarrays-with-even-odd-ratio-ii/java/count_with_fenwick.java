class Solution {
    public long countRatioSubarrays(int[] nums, int a, int b) {
        int n = nums.length;
        long[] pre = new long[n + 1]; // even: +b, odd: -a
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + (nums[i] % 2 == 0 ? b : -(long) a);
        }
        long[] sorted = pre.clone();
        Arrays.sort(sorted);
        int[] tree = new int[n + 2];
        long count = 0;
        for (int j = 0; j <= n; j++) {
            int lowRank = lowerBound(sorted, pre[j]); // earlier prefixes >= pre[j] are those with rank >= lowRank
            count += j - prefixCount(tree, lowRank); // earlier ones minus those strictly smaller
            for (int p = lowRank + 1; p <= n + 1; p += p & -p) {
                tree[p]++;
            }
        }
        return count;
    }

    private int lowerBound(long[] a, long v) {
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

    private int prefixCount(int[] tree, int k) { // how many added ranks are < k
        int s = 0;
        for (int p = k; p > 0; p -= p & -p) {
            s += tree[p];
        }
        return s;
    }
}
