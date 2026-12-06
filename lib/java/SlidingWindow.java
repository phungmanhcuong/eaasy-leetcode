/** Longest subarray with sum <= limit (all numbers >= 0): grow on the right, shrink on the left until valid. */
final class SlidingWindow {
    static int longestWindow(int[] nums, long limit) {
        int best = 0;
        int left = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            total += nums[right];
            while (total > limit) {
                total -= nums[left++];
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
