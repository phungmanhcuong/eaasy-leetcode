class Solution {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int m = pattern.length;
        int count = 0;
        for (int i = 0; i + m < nums.length; i++) {
            boolean ok = true;
            for (int k = 0; k < m && ok; k++) {
                ok = Integer.compare(nums[i + k + 1], nums[i + k]) == pattern[k]; // up = 1, same = 0, down = -1
            }
            if (ok) {
                count++;
            }
        }
        return count;
    }
}
