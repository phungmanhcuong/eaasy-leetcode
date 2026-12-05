class Solution {
    public int maxRectangleArea(int[][] points) {
        Set<Long> have = new HashSet<>();
        for (int[] p : points) {
            have.add(key(p[0], p[1]));
        }
        int best = -1;
        for (int[] a : points) {
            for (int[] b : points) {
                if (a[0] >= b[0] || a[1] >= b[1]) {
                    continue; // a is the bottom-left, b the top-right corner
                }
                if (!have.contains(key(a[0], b[1])) || !have.contains(key(b[0], a[1]))) {
                    continue; // the other two corners are missing
                }
                int onOrInside = 0;
                for (int[] p : points) {
                    if (p[0] >= a[0] && p[0] <= b[0] && p[1] >= a[1] && p[1] <= b[1]) {
                        onOrInside++;
                    }
                }
                if (onOrInside == 4) { // only the four corners
                    best = Math.max(best, (b[0] - a[0]) * (b[1] - a[1]));
                }
            }
        }
        return best;
    }

    private long key(int x, int y) {
        return (long) x * 1_000_003 + y;
    }
}
