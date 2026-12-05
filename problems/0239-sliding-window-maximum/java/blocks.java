class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n]; // left[i]: maximum from the start of i's block up to i
        int[] right = new int[n]; // right[i]: maximum from i up to the end of i's block
        for (int i = 0; i < n; i++) {
            left[i] = i % k == 0 ? nums[i] : Math.max(left[i - 1], nums[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            right[i] = (i % k == k - 1 || i == n - 1) ? nums[i] : Math.max(right[i + 1], nums[i]);
        }
        int[] res = new int[n - k + 1];
        for (int i = 0; i + k <= n; i++) {
            // the window i..i+k-1 is a suffix of one block followed by a prefix of the next
            res[i] = Math.max(right[i], left[i + k - 1]);
        }
        return res;
    }
}
