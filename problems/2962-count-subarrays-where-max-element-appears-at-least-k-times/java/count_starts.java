class Solution {
    public long countSubarrays(int[] nums, int k) {
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        long total = 0;
        int copies = 0; // copies of the largest value in the window
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == top) {
                copies++;
            }
            while (copies >= k) { // still enough without nums[left]?
                if (nums[left] == top) {
                    copies--;
                }
                left++;
            }
            total += left; // starts 0..left-1 all have at least k copies
        }
        return total;
    }
}
