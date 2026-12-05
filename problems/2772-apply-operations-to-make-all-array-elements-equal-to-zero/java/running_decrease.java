class Solution {
    public boolean checkArray(int[] nums, int k) {
        int n = nums.length;
        long[] endAt = new long[n + 1]; // how much lowering stops at each index
        long active = 0; // total lowering applied to the current index by earlier windows
        for (int i = 0; i < n; i++) {
            active -= endAt[i];
            long left = nums[i] - active;
            if (left < 0) {
                return false; // lowered too much
            }
            if (left > 0) {
                if (i + k > n) {
                    return false; // a window starting here would run past the end
                }
                active += left; // start `left` windows here
                endAt[i + k] += left;
            }
        }
        return true;
    }
}
