class Solution {
    public long getSum(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        int m = 2 * n + 1; // separators (0) between and around the numbers
        int[] t = new int[m];
        for (int i = 0; i < n; i++) {
            t[2 * i + 1] = nums[i];
        }
        int[] rad = new int[m]; // t[i - rad .. i + rad] is a palindrome
        int center = 0;
        int right = 0;
        long best = 0;
        for (int i = 0; i < m; i++) {
            int r = i < right ? Math.min(right - i, rad[2 * center - i]) : 0; // reuse the mirror's answer
            while (i - r - 1 >= 0 && i + r + 1 < m && t[i - r - 1] == t[i + r + 1]) {
                r++;
            }
            rad[i] = r;
            if (i + r > right) {
                center = i;
                right = i + r;
            }
            if (r > 0) {
                int start = (i - r) / 2; // back to positions in nums: length r
                best = Math.max(best, pre[start + r] - pre[start]);
            }
        }
        return best;
    }
}
