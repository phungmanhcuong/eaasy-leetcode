class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int count = 0;
        int lastTooBig = -1; // last index with nums[i] > right: a valid subarray must start after it
        int lastInRange = -1; // last index with nums[i] >= left: a valid subarray must contain such an element
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > right) {
                lastTooBig = i;
            }
            if (nums[i] >= left) {
                lastInRange = i;
            }
            // subarrays ending at i: start in (lastTooBig, lastInRange]
            count += Math.max(0, lastInRange - lastTooBig);
        }
        return count;
    }
}
