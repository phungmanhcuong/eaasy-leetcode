class Solution {
    public long maxSum(int[] nums, int k, int mul) {
        int[] s = nums.clone();
        Arrays.sort(s);
        long total = 0;
        for (int t = 0; t < k; t++) {
            long x = s[s.length - 1 - t]; // the t-th largest
            long factor = Math.max(1, mul - t); // multiply only when it beats adding as is
            total += x * factor;
        }
        return total;
    }
}
