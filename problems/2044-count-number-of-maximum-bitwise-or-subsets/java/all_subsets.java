class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int target = 0;
        for (int x : nums) {
            target |= x; // OR only adds bits, so all numbers together give the maximum
        }
        int n = nums.length;
        int count = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            int or = 0;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1) {
                    or |= nums[i];
                }
            }
            if (or == target) {
                count++;
            }
        }
        return count;
    }
}
