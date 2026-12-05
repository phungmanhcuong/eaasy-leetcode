class Solution {
    public int[][] outerTrees(int[][] trees) {
        int n = trees.length;
        if (n <= 3) {
            return trees; // one, two or three points are all on their own hull
        }
        int[][] p = trees.clone();
        Arrays.sort(p, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        int[][] hull = new int[2 * n][];
        int size = 0;
        for (int i = 0; i < n; i++) { // lower hull, left to right
            while (size >= 2 && cross(hull[size - 2], hull[size - 1], p[i]) < 0) {
                size--; // a clockwise turn: the middle point is inside
            }
            hull[size++] = p[i];
        }
        int lower = size;
        for (int i = n - 2; i >= 0; i--) { // upper hull, right to left
            while (size > lower && cross(hull[size - 2], hull[size - 1], p[i]) < 0) {
                size--;
            }
            hull[size++] = p[i];
        }
        // points on a degenerate hull (all collinear) and the start point appear twice: remove duplicates
        Set<Long> seen = new HashSet<>();
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (seen.add(hull[i][0] * 1000L + hull[i][1])) {
                res.add(hull[i]);
            }
        }
        return res.toArray(new int[0][]);
    }

    /** > 0: o -> a -> b turns left (counter-clockwise); < 0: right; 0: the three points are collinear. */
    private int cross(int[] o, int[] a, int[] b) {
        return (a[0] - o[0]) * (b[1] - o[1]) - (a[1] - o[1]) * (b[0] - o[0]);
    }
}
