class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int missing = n * (n + 1) / 2; // 0 + 1 + ... + n
        for (int x : nums) {
            missing -= x;
        }
        return missing;
    }
}
