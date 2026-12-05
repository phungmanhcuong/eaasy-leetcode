class Solution {
    public int countGoodRotations(int[] nums) {
        int n = nums.length;
        int half = n / 2;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long window = 0; // first half of the rotation starting at 0
        for (int i = 0; i < half; i++) {
            window += nums[i];
        }
        int good = 0;
        for (int r = 0; r < n; r++) {
            if (2 * window > total) {
                good++; // first half beats the second half
            }
            window += nums[(r + half) % n] - nums[r]; // move the window one step around the circle
        }
        return good;
    }
}
