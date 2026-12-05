class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> points = build(buildings, 0, buildings.length - 1);
        List<List<Integer>> res = new ArrayList<>();
        for (int[] p : points) {
            res.add(List.of(p[0], p[1]));
        }
        return res;
    }

    private List<int[]> build(int[][] b, int lo, int hi) {
        if (lo > hi) {
            return new ArrayList<>();
        }
        if (lo == hi) { // one building: up at its left edge, down at its right edge
            List<int[]> one = new ArrayList<>();
            one.add(new int[] {b[lo][0], b[lo][2]});
            one.add(new int[] {b[lo][1], 0});
            return one;
        }
        int mid = (lo + hi) >>> 1;
        return merge(build(b, lo, mid), build(b, mid + 1, hi));
    }

    /** Merges two skylines: at every x the height is the larger of the two current heights. */
    private List<int[]> merge(List<int[]> a, List<int[]> b) {
        List<int[]> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        int ha = 0; // current height of skyline a
        int hb = 0; // current height of skyline b
        while (i < a.size() || j < b.size()) {
            int x;
            if (j == b.size() || (i < a.size() && a.get(i)[0] < b.get(j)[0])) {
                x = a.get(i)[0];
                ha = a.get(i++)[1];
            } else if (i == a.size() || b.get(j)[0] < a.get(i)[0]) {
                x = b.get(j)[0];
                hb = b.get(j++)[1];
            } else { // both change at the same x
                x = a.get(i)[0];
                ha = a.get(i++)[1];
                hb = b.get(j++)[1];
            }
            int height = Math.max(ha, hb);
            if (res.isEmpty() || res.get(res.size() - 1)[1] != height) {
                res.add(new int[] {x, height});
            }
        }
        return res;
    }
}
