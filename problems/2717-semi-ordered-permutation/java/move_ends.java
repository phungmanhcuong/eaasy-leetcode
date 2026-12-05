class Solution {
    public int semiOrderedPermutation(int[] nums) {
        int n = nums.length;
        int one = 0;
        int last = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                one = i;
            }
            if (nums[i] == n) {
                last = i;
            }
        }
        int swaps = one + (n - 1 - last); // 1 walks to the front, n walks to the back
        return one > last ? swaps - 1 : swaps; // they pass each other: one swap moves both
    }
}
