class Solution {
    public int maximumCount(int[] nums) {
        int negatives = firstAtLeast(nums, 0); // everything before the first number >= 0
        int positives = nums.length - firstAtLeast(nums, 1); // everything from the first number >= 1
        return Math.max(negatives, positives);
    }

    private int firstAtLeast(int[] a, int v) {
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
