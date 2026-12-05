class Solution {
    public int passThePillow(int n, int time) {
        int t = time % (2 * (n - 1)); // one trip there and back
        return t < n ? t + 1 : 2 * n - 1 - t; // going forward, or coming back
    }
}
