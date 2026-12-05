class Solution {
    public long minOperations(int[] nums1, int[] nums2) {
        int n = nums1.length;
        long last = nums2[n]; // the extra number at the end
        long total = 1; // the copy itself
        long extra = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long a = nums1[i];
            long b = nums2[i];
            total += Math.abs(a - b);
            long lo = Math.min(a, b);
            long hi = Math.max(a, b);
            long gap = last < lo ? lo - last : last > hi ? last - hi : 0; // copy it on the way
            extra = Math.min(extra, gap);
        }
        return total + extra;
    }
}
