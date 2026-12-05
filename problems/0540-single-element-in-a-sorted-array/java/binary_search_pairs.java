class Solution {
    public int singleNonDuplicate(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (mid % 2 == 1) {
                mid--; // look at an even index: the first slot of a pair, if nothing is disturbed yet
            }
            if (nums[mid] == nums[mid + 1]) {
                lo = mid + 2; // this pair is intact: the single element is further right
            } else {
                hi = mid; // the pairing is already broken here: the single is at mid or to the left
            }
        }
        return nums[lo];
    }
}
