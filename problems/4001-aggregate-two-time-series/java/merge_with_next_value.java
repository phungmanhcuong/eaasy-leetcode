class Solution {
    public List<List<Integer>> aggregateTimeSeries(int[][] series1, int[][] series2) {
        List<List<Integer>> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < series1.length || j < series2.length) {
            long t1 = i < series1.length ? series1[i][0] : Long.MAX_VALUE;
            long t2 = j < series2.length ? series2[j][0] : Long.MAX_VALUE;
            long t = Math.min(t1, t2); // the next timestamp in either series
            long v1 = i < series1.length ? series1[i][1] : 0; // series1's next value at or after t
            long v2 = j < series2.length ? series2[j][1] : 0;
            res.add(List.of((int) t, (int) (v1 + v2)));
            if (t1 == t) {
                i++;
            }
            if (t2 == t) {
                j++;
            }
        }
        return res;
    }
}
