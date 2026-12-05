class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        int[] sums = new int[n * (n + 1) / 2];
        int t = 0;
        for (int i = 0; i < n; i++) {
            int s = 0;
            for (int j = i; j < n; j++) {
                s += nums[j]; // sum of nums[i..j]
                sums[t++] = s;
            }
        }
        Arrays.sort(sums);
        long total = 0;
        for (int i = left - 1; i < right; i++) { // positions are counted from 1
            total += sums[i];
        }
        return (int) (total % 1_000_000_007);
    }
}
