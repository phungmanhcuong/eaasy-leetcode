class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long count = 0;
        int bad = -1; // the last index with a number outside [minK, maxK]
        int lastMin = -1;
        int lastMax = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < minK || nums[i] > maxK) {
                bad = i;
            }
            if (nums[i] == minK) {
                lastMin = i;
            }
            if (nums[i] == maxK) {
                lastMax = i;
            }
            // starts after `bad` and at or before both the last minK and the last maxK
            count += Math.max(0, Math.min(lastMin, lastMax) - bad);
        }
        return count;
    }
}
