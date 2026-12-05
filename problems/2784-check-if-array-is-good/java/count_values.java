class Solution {
    public boolean isGood(int[] nums) {
        int n = nums.length - 1; // the array should be a permutation of 1..n with n twice
        int[] count = new int[n + 1];
        for (int x : nums) {
            if (x < 1 || x > n) {
                return false;
            }
            count[x]++;
        }
        for (int v = 1; v < n; v++) {
            if (count[v] != 1) {
                return false;
            }
        }
        return count[n] == 2;
    }
}
