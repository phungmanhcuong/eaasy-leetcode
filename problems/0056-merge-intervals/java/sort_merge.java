class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        for (int[] cur : intervals) {
            int[] last = res.isEmpty() ? null : res.get(res.size() - 1);
            if (last != null && cur[0] <= last[1]) {
                last[1] = Math.max(last[1], cur[1]); // overlaps the open block: extend it
            } else {
                res.add(new int[] {cur[0], cur[1]}); // a gap: open a new block
            }
        }
        return res.toArray(new int[0][]);
    }
}
