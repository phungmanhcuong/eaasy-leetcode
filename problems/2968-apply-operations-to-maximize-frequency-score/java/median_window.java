class Solution {
    public int maxFrequencyScore(int[] nums, long k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + a[i];
        }
        int best = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            while (cost(a, pre, left, right) > k) {
                left++; // too expensive: drop the smallest number
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** Cost to move a[l..r] to their median. */
    private long cost(int[] a, long[] pre, int l, int r) {
        int m = (l + r) / 2;
        long below = (long) a[m] * (m - l) - (pre[m] - pre[l]); // raise the smaller ones
        long above = (pre[r + 1] - pre[m + 1]) - (long) a[m] * (r - m); // lower the bigger ones
        return below + above;
    }
}
