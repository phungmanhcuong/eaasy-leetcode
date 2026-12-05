class Solution {
    public int minZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        int cur = 0; // how much the used queries can lower index i
        int used = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            while (cur < nums[i]) { // not enough: take the next query
                if (used == queries.length) {
                    return -1;
                }
                int l = queries[used][0];
                int r = queries[used][1];
                int v = queries[used][2];
                used++;
                if (r < i) {
                    continue; // it only covers indexes we already passed
                }
                if (l <= i) {
                    cur += v; // it covers i right now
                } else {
                    diff[l] += v; // it starts later
                }
                diff[r + 1] -= v;
            }
        }
        return used;
    }
}
