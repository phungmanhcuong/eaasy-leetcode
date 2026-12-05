class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long sum1 = 0;
        long sum2 = 0;
        int zeros1 = 0;
        int zeros2 = 0;
        for (int x : nums1) {
            sum1 += Math.max(x, 1); // a 0 becomes at least 1
            if (x == 0) {
                zeros1++;
            }
        }
        for (int x : nums2) {
            sum2 += Math.max(x, 1);
            if (x == 0) {
                zeros2++;
            }
        }
        if ((sum1 < sum2 && zeros1 == 0) || (sum2 < sum1 && zeros2 == 0)) {
            return -1; // the smaller side has no zero to grow
        }
        return Math.max(sum1, sum2);
    }
}
