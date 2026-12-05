class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int end = -1; // last index holding a value smaller than something before it
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (nums[i] < max) {
                end = i; // out of place: a larger value stands to its left
            } else {
                max = nums[i];
            }
        }
        if (end == -1) {
            return 0; // already sorted
        }
        int start = 0; // first index holding a value larger than something after it
        int min = Integer.MAX_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] > min) {
                start = i; // out of place: a smaller value stands to its right
            } else {
                min = nums[i];
            }
        }
        return end - start + 1;
    }
}
