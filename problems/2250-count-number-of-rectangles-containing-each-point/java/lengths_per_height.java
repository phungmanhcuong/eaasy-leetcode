class Solution {
    public int[] countRectangles(int[][] rectangles, int[][] points) {
        List<List<Integer>> byHeight = new ArrayList<>(); // height -> sorted lengths
        for (int h = 0; h <= 100; h++) {
            byHeight.add(new ArrayList<>());
        }
        for (int[] r : rectangles) {
            byHeight.get(r[1]).add(r[0]);
        }
        for (List<Integer> list : byHeight) {
            Collections.sort(list);
        }
        int[] res = new int[points.length];
        for (int q = 0; q < points.length; q++) {
            int x = points[q][0];
            for (int h = points[q][1]; h <= 100; h++) { // only rectangles tall enough
                List<Integer> list = byHeight.get(h);
                int lo = 0;
                int hi = list.size();
                while (lo < hi) { // the first length >= x
                    int mid = (lo + hi) / 2;
                    if (list.get(mid) < x) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                res[q] += list.size() - lo;
            }
        }
        return res;
    }
}
