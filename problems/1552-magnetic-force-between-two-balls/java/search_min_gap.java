class Solution {
    public int maxDistance(int[] position, int m) {
        int[] p = position.clone();
        Arrays.sort(p);
        int lo = 1;
        int hi = p[p.length - 1] - p[0]; // the largest smallest-gap that still fits m balls
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (fits(p, m, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Place balls from the left, each as soon as it is at least `gap` after the previous one. */
    private boolean fits(int[] p, int m, int gap) {
        int placed = 1;
        int last = p[0];
        for (int x : p) {
            if (x - last >= gap) {
                placed++;
                last = x;
            }
        }
        return placed >= m;
    }
}
