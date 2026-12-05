class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] endHere = new int[n]; // non-decreasing run ending at i
        int[] startHere = new int[n]; // non-decreasing run starting at i
        for (int i = 0; i < n; i++) {
            endHere[i] = i > 0 && nums[i - 1] <= nums[i] ? endHere[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            startHere[i] = i + 1 < n && nums[i] <= nums[i + 1] ? startHere[i + 1] + 1 : 1;
        }
        int best = 1;
        for (int i = 0; i < n; i++) { // replace nums[i]
            int left = i > 0 ? endHere[i - 1] : 0;
            int right = i + 1 < n ? startHere[i + 1] : 0;
            best = Math.max(best, Math.max(left, right) + 1); // extend one side
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                best = Math.max(best, left + 1 + right); // a value between joins both sides
            }
        }
        return best;
    }
}
