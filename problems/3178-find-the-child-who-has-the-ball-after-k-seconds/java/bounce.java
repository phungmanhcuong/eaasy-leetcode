class Solution {
    public int numberOfChild(int n, int k) {
        int t = k % (2 * (n - 1)); // one full round trip brings it back to child 0
        return t < n ? t : 2 * (n - 1) - t; // going out, or coming back
    }
}
