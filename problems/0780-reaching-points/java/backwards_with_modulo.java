class Solution {
    public boolean reachingPoints(int sx, int sy, int tx, int ty) {
        while (tx > sx && ty > sy && tx != ty) {
            // the larger coordinate was the last one changed; undo all consecutive steps of that kind
            if (tx > ty) {
                tx %= ty;
            } else {
                ty %= tx;
            }
        }
        if (tx == sx && ty == sy) {
            return true;
        }
        if (tx == sx) {
            return ty > sy && (ty - sy) % sx == 0; // only y can still shrink, in steps of sx
        }
        if (ty == sy) {
            return tx > sx && (tx - sx) % sy == 0;
        }
        return false;
    }
}
