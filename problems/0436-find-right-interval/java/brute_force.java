class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int j = 0; j < n; j++) {
                if (intervals[j][0] >= intervals[i][1]
                        && (res[i] == -1 || intervals[j][0] < intervals[res[i]][0])) {
                    res[i] = j; // a smaller qualifying start
                }
            }
        }
        return res;
    }
}
