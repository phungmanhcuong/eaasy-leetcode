class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] res = new int[nums.length];
        int idx = 0;
        for (int x : nums) {
            if (x % 2 == 0) {
                res[idx++] = x;
            }
        }
        for (int x : nums) {
            if (x % 2 == 1) {
                res[idx++] = x;
            }
        }
        return res;
    }
}
