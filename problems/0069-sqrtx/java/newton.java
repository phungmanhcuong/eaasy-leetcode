class Solution {
    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }
        long r = x; // start above the root; the sequence then only decreases
        while (r * r > x) {
            r = (r + x / r) / 2; // the average of r and x / r
        }
        return (int) r;
    }
}
