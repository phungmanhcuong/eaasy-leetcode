class Solution {
    public boolean reachingPoints(int sx, int sy, int tx, int ty) {
        while (tx >= sx && ty >= sy) {
            if (tx == sx && ty == sy) {
                return true;
            }
            if (tx == ty) {
                return false; // (a, a) has no predecessor with positive coordinates
            }
            if (tx > ty) {
                tx -= ty; // the last move was (x, y) -> (x + y, y)
            } else {
                ty -= tx;
            }
        }
        return false;
    }
}
