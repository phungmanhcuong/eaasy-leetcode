class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfExtremes(nums, true) - sumOfExtremes(nums, false);
    }

    /** Sum over all subarrays of their max (or min). */
    private long sumOfExtremes(int[] nums, boolean max) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>(); // indexes; their values keep getting less extreme
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n
                    || (max ? nums[stack.peek()] <= nums[i] : nums[stack.peek()] >= nums[i]))) {
                int mid = stack.pop(); // i is the first index to the right that beats nums[mid]
                int left = stack.isEmpty() ? -1 : stack.peek(); // the nearest index to the left that beats it
                total += (long) nums[mid] * (mid - left) * (i - mid); // subarrays where nums[mid] is the extreme
            }
            stack.push(i);
        }
        return total;
    }
}
