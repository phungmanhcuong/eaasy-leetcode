class Solution {
    private int sx;
    private int sy;

    public int minMoves(int sx, int sy, int tx, int ty) {
        this.sx = sx;
        this.sy = sy;
        long r = back(tx, ty);
        return r >= Integer.MAX_VALUE ? -1 : (int) r;
    }

    /** Fewest moves from the start to (x, y), by undoing the last move. */
    private long back(long x, long y) {
        if (x == sx && y == sy) {
            return 0;
        }
        if (x < sx || y < sy || (x == 0 && y == 0)) {
            return Integer.MAX_VALUE; // went below the start, or stuck at (0, 0)
        }
        if (x == y) { // the last move came from (0, y) or (x, 0)
            return 1 + Math.min(back(0, y), back(x, 0));
        }
        if (x > y) { // the last move changed x
            if (x >= 2 * y) {
                return x % 2 == 0 ? 1 + back(x / 2, y) : Integer.MAX_VALUE; // x was the max: x doubled
            }
            return 1 + back(x - y, y); // y was the max: y was added
        }
        if (y >= 2 * x) {
            return y % 2 == 0 ? 1 + back(x, y / 2) : Integer.MAX_VALUE;
        }
        return 1 + back(x, y - x);
    }
}
