class Solution {
    public int maxPathLength(int[][] coordinates, int k) {
        int x0 = coordinates[k][0];
        int y0 = coordinates[k][1];
        List<int[]> below = new ArrayList<>(); // strictly smaller in both x and y
        List<int[]> above = new ArrayList<>(); // strictly bigger in both
        for (int[] c : coordinates) {
            if (c[0] < x0 && c[1] < y0) {
                below.add(c);
            } else if (c[0] > x0 && c[1] > y0) {
                above.add(c);
            }
        }
        return lis(below) + 1 + lis(above);
    }

    /** Longest chain with x and y both strictly increasing. */
    private int lis(List<int[]> pts) {
        // sort by x; for equal x put bigger y first so two points with the same x are never both chosen
        pts.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int[] tails = new int[pts.size()];
        int len = 0;
        for (int[] p : pts) {
            int lo = 0;
            int hi = len;
            while (lo < hi) { // first tail >= p[1]
                int mid = (lo + hi) / 2;
                if (tails[mid] < p[1]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = p[1];
            if (lo == len) {
                len++;
            }
        }
        return len;
    }
}
