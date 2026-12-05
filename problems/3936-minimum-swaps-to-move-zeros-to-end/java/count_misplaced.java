class Solution {
    public int minimumSwaps(int[] nums) {
        int n = nums.length;
        int zeros = 0;
        for (int x : nums) {
            if (x == 0) {
                zeros++;
            }
        }
        int swaps = 0;
        for (int i = n - zeros; i < n; i++) {
            if (nums[i] != 0) {
                swaps++; // a non-zero number in the zeros' area
            }
        }
        return swaps;
    }
}
