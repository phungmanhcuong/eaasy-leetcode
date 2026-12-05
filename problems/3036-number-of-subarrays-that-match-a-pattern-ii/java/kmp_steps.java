class Solution {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int m = pattern.length;
        int[] fail = new int[m]; // KMP failure function of the pattern
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && pattern[i] != pattern[j]) {
                j = fail[j - 1];
            }
            if (pattern[i] == pattern[j]) {
                j++;
            }
            fail[i] = j;
        }
        int count = 0;
        for (int i = 1, j = 0; i < nums.length; i++) {
            int step = Integer.compare(nums[i], nums[i - 1]); // up = 1, same = 0, down = -1
            while (j > 0 && step != pattern[j]) {
                j = fail[j - 1];
            }
            if (step == pattern[j]) {
                j++;
            }
            if (j == m) {
                count++;
                j = fail[j - 1];
            }
        }
        return count;
    }
}
