class Solution {
    public int compareBitonicSums(int[] nums) {
        int peak = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[peak]) {
                peak = i; // the single largest number
            }
        }
        long up = 0;
        long down = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i <= peak) {
                up += nums[i];
            }
            if (i >= peak) {
                down += nums[i]; // the peak counts on both sides
            }
        }
        if (up == down) {
            return -1;
        }
        return up > down ? 0 : 1;
    }
}
