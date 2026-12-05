class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        List<int[]> res = new ArrayList<>();
        int blockStart = 0; // index in `starts` where the current block begins
        for (int i = 0; i < n; i++) {
            // the i-th end closes a block when the next start lies strictly behind it
            if (i == n - 1 || starts[i + 1] > ends[i]) {
                res.add(new int[] {starts[blockStart], ends[i]});
                blockStart = i + 1;
            }
        }
        return res.toArray(new int[0][]);
    }
}
