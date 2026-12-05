class Solution {
    public int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1; // the target, if present, lies in nums[lo..hi]
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2; // avoids overflow of lo + hi
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                lo = mid + 1; // mid and everything left of it are too small
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}
