class Solution {
    public boolean isReachableAtTime(int sx, int sy, int fx, int fy, int t) {
        int need = Math.max(Math.abs(sx - fx), Math.abs(sy - fy)); // diagonal steps cover both directions
        if (need == 0) {
            return t != 1; // you must move each second, and cannot come back in one step
        }
        return t >= need; // extra seconds can be wasted
    }
}
