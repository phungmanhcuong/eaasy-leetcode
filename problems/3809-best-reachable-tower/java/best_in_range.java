class Solution {
    public int[] bestTower(int[][] towers, int[] center, int radius) {
        int[] best = null;
        for (int[] t : towers) {
            if (Math.abs(t[0] - center[0]) + Math.abs(t[1] - center[1]) > radius) {
                continue; // out of reach
            }
            if (best == null || t[2] > best[2]
                    || (t[2] == best[2] && (t[0] < best[0] || (t[0] == best[0] && t[1] < best[1])))) {
                best = t; // higher quality, or the same with smaller coordinates
            }
        }
        return best == null ? new int[] {-1, -1} : new int[] {best[0], best[1]};
    }
}
