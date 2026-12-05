class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int m = a.length / 2; // the median (upper middle for even length)
        long ops = 0;
        for (int i = m; i < a.length && a[i] < k; i++) {
            ops += k - a[i]; // raise the median and bigger ones that are still too small
        }
        for (int i = m; i >= 0 && a[i] > k; i--) {
            ops += a[i] - k; // lower the median and smaller ones that are still too big
        }
        return ops;
    }
}
