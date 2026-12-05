class Solution {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long lo = -10_000_000_000L;
        long hi = 10_000_000_000L;
        while (lo < hi) { // the smallest value with at least k products <= it
            long mid = Math.floorDiv(lo + hi, 2);
            if (countAtMost(nums1, nums2, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** How many pairs have a * b <= x. */
    private long countAtMost(int[] nums1, int[] nums2, long x) {
        long count = 0;
        int m = nums2.length;
        for (int a : nums1) {
            if (a == 0) {
                count += x >= 0 ? m : 0;
            } else if (a > 0) { // b <= x / a (rounded down): a prefix of nums2
                long limit = Math.floorDiv(x, a);
                count += firstAbove(nums2, limit);
            } else { // b >= x / a (rounded up): a suffix of nums2
                long limit = ceilDiv(x, a);
                count += m - firstAtLeast(nums2, limit);
            }
        }
        return count;
    }

    private long ceilDiv(long x, long a) {
        return -Math.floorDiv(-x, a);
    }

    private int firstAbove(int[] arr, long v) { // first index with arr[i] > v
        int lo = 0;
        int hi = arr.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] <= v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private int firstAtLeast(int[] arr, long v) { // first index with arr[i] >= v
        int lo = 0;
        int hi = arr.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] < v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
