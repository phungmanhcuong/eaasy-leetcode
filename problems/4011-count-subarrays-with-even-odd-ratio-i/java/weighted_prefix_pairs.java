class Solution {
    public int countRatioSubarrays(int[] nums, int a, int b) {
        int n = nums.length;
        long[] pre = new long[n + 1]; // even: +b, odd: -a
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + (nums[i] % 2 == 0 ? b : -a);
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (pre[j] - pre[i] <= 0) { // b * evens <= a * odds
                    count++;
                }
            }
        }
        return count;
    }
}
