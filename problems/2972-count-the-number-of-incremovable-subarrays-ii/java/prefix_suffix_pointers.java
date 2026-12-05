class Solution {
    public long incremovableSubarrayCount(int[] nums) {
        int n = nums.length;
        int i = 0;
        while (i + 1 < n && nums[i] < nums[i + 1]) {
            i++; // nums[0..i] is the longest increasing prefix
        }
        if (i == n - 1) {
            return (long) n * (n + 1) / 2; // already increasing: every subarray works
        }
        long count = i + 2; // keep no suffix: keep a prefix of length 0..i+1
        for (int j = n - 1; j > 0; j--) { // keep the suffix nums[j..]
            while (i >= 0 && nums[i] >= nums[j]) {
                i--; // this prefix end is too big to sit before nums[j]
            }
            count += i + 2; // prefix lengths 0..i+1 all fit
            if (nums[j - 1] >= nums[j]) {
                break; // the suffix cannot grow further left
            }
        }
        return count;
    }
}
