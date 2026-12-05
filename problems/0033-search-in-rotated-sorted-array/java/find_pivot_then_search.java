class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        // 1. index of the smallest value: the first position whose value is <= the last value
        int lo = 0;
        int hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] <= nums[n - 1]) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        int pivot = lo;
        // 2. ordinary binary search in the side that can hold the target
        if (target <= nums[n - 1]) {
            lo = pivot;
            hi = n - 1;
        } else {
            lo = 0;
            hi = pivot - 1;
        }
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}
