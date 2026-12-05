class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int[] res = new int[n];
        int left = 0; // sum of the numbers before i (all smaller or equal: the array is sorted)
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int right = total - left - x; // sum of the numbers after i (all larger or equal)
            res[i] = (i * x - left) + (right - (n - 1 - i) * x);
            left += x;
        }
        return res;
    }
}
