class Solution {
    public int[] searchRange(int[] nums, int target) {
        return new int[] {find(nums, target, true), find(nums, target, false)};
    }

    private int find(int[] nums, int target, boolean leftmost) {
        int lo = 0;
        int hi = nums.length - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] < target) {
                lo = mid + 1;
            } else if (nums[mid] > target) {
                hi = mid - 1;
            } else {
                found = mid; // a hit: remember it and keep looking on the wanted side
                if (leftmost) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return found;
    }
}
