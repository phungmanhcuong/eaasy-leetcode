class Solution {
    public List<List<Integer>> filterOccupiedIntervals(int[][] occupiedIntervals, int freeStart, int freeEnd) {
        int[][] iv = occupiedIntervals.clone();
        Arrays.sort(iv, (a, b) -> Integer.compare(a[0], b[0]));
        List<long[]> merged = new ArrayList<>();
        for (int[] cur : iv) {
            if (!merged.isEmpty() && cur[0] <= merged.get(merged.size() - 1)[1] + 1) { // overlaps or touches
                long[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            } else {
                merged.add(new long[] {cur[0], cur[1]});
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        for (long[] m : merged) {
            if (m[0] <= freeStart - 1) { // the part before the free range
                res.add(List.of((int) m[0], (int) Math.min(m[1], freeStart - 1L)));
            }
            if (freeEnd + 1L <= m[1]) { // the part after it
                res.add(List.of((int) Math.max(m[0], freeEnd + 1L), (int) m[1]));
            }
        }
        return res;
    }
}
