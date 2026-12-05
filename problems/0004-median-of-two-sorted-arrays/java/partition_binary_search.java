class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1); // search on the shorter array
        }
        int m = nums1.length;
        int n = nums2.length;
        int half = (m + n + 1) / 2; // size of the left part; it gets the middle value when the total is odd
        int lo = 0;
        int hi = m;
        while (lo <= hi) {
            int i = (lo + hi) >>> 1; // values taken from nums1 into the left part
            int j = half - i; // values taken from nums2 into the left part
            int left1 = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = i == m ? Integer.MAX_VALUE : nums1[i];
            int left2 = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = j == n ? Integer.MAX_VALUE : nums2[j];
            if (left1 > right2) {
                hi = i - 1; // took too many from nums1
            } else if (left2 > right1) {
                lo = i + 1; // took too few from nums1
            } else {
                int maxLeft = Math.max(left1, left2);
                if ((m + n) % 2 == 1) {
                    return maxLeft;
                }
                return (maxLeft + (double) Math.min(right1, right2)) / 2;
            }
        }
        throw new IllegalArgumentException("inputs are not sorted");
    }
}
