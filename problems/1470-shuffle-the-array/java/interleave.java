class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2 * n];
        for (int i = 0; i < n; i++) {
            res[2 * i] = nums[i]; // x_i from the first half
            res[2 * i + 1] = nums[i + n]; // y_i from the second half
        }
        return res;
    }
}
