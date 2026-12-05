class Solution {
    public int minMovesToCaptureTheQueen(int a, int b, int c, int d, int e, int f) {
        // rook at (a, b), bishop at (c, d), queen at (e, f)
        if (a == e && !(c == a && between(b, d, f))) {
            return 1; // same row, bishop not in the way
        }
        if (b == f && !(d == b && between(a, c, e))) {
            return 1; // same column, bishop not in the way
        }
        if (c - d == e - f && !(a - b == c - d && between(c, a, e))) {
            return 1; // same diagonal, rook not in the way
        }
        if (c + d == e + f && !(a + b == c + d && between(c, a, e))) {
            return 1; // same anti-diagonal, rook not in the way
        }
        return 2; // the rook can always get there in two moves
    }

    /** Is m strictly between x and y? */
    private boolean between(int x, int m, int y) {
        return Math.min(x, y) < m && m < Math.max(x, y);
    }
}
