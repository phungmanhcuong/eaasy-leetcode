class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[] sq = new long[n];
        for (int i = 0; i < n; i++) {
            sq[i] = (long) nums[i] * nums[i];
        }
        Arrays.sort(sq);
        int plus = (n + 1) / 2; // spots 0, 2, 4, ... are added
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += i >= n - plus ? sq[i] : -sq[i]; // the largest squares get the plus
        }
        return total;
    }
}
