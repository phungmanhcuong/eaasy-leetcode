class Solution {
    public boolean isZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        for (int[] q : queries) {
            diff[q[0]]++;
            diff[q[1] + 1]--;
        }
        int cover = 0; // queries covering index i
        for (int i = 0; i < n; i++) {
            cover += diff[i];
            if (cover < nums[i]) {
                return false; // not enough queries to lower it to 0
            }
        }
        return true;
    }
}
