class Solution {
    public int countQuadruplets(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> diff = new HashMap<>(); // nums[d] - nums[c] for c < d, with c after the current b
        int count = 0;
        for (int b = n - 3; b >= 1; b--) {
            int c = b + 1;
            for (int d = c + 1; d < n; d++) {
                diff.merge(nums[d] - nums[c], 1, Integer::sum); // pairs (c, d) now allowed
            }
            for (int a = 0; a < b; a++) {
                count += diff.getOrDefault(nums[a] + nums[b], 0); // a + b + c = d  is  a + b = d - c
            }
        }
        return count;
    }
}
