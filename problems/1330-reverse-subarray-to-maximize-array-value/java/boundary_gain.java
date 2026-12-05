class Solution {
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        int base = 0;
        for (int i = 0; i + 1 < n; i++) {
            base += Math.abs(nums[i] - nums[i + 1]);
        }
        int gain = 0;
        // reversing a part that starts at index 0 or ends at index n - 1 changes only one pair
        for (int i = 0; i + 1 < n; i++) {
            int pair = Math.abs(nums[i] - nums[i + 1]);
            gain = Math.max(gain, Math.abs(nums[0] - nums[i + 1]) - pair); // reverse nums[0..i]
            gain = Math.max(gain, Math.abs(nums[n - 1] - nums[i]) - pair); // reverse nums[i+1..n-1]
        }
        // reversing a part in the middle changes two pairs; the best case is
        // 2 * (largest "smaller value of a pair" - smallest "larger value of a pair")
        int maxOfMins = Integer.MIN_VALUE;
        int minOfMaxes = Integer.MAX_VALUE;
        for (int i = 0; i + 1 < n; i++) {
            maxOfMins = Math.max(maxOfMins, Math.min(nums[i], nums[i + 1]));
            minOfMaxes = Math.min(minOfMaxes, Math.max(nums[i], nums[i + 1]));
        }
        if (n > 1) {
            gain = Math.max(gain, 2 * (maxOfMins - minOfMaxes));
        }
        return base + gain;
    }
}
