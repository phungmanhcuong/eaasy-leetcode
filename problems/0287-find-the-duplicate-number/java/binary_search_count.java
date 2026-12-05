class Solution {
    public int findDuplicate(int[] nums) {
        int lo = 1;
        int hi = nums.length - 1; // the values are 1..n with n = length - 1
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            int count = 0;
            for (int x : nums) {
                if (x <= mid) {
                    count++;
                }
            }
            if (count > mid) {
                hi = mid; // more than mid numbers squeezed into 1..mid: the duplicate is there
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
