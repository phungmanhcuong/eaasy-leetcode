class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int hits = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == target) {
                    hits++;
                }
                if (2 * hits > j - i + 1) { // more than half
                    count++;
                }
            }
        }
        return count;
    }
}
