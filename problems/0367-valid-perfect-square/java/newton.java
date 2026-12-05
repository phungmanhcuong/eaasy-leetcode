class Solution {
    public boolean isPerfectSquare(int num) {
        long r = num; // start above the root and descend
        while (r * r > num) {
            r = (r + num / r) / 2; // average of r and num / r
        }
        return r * r == num; // r is now floor(sqrt(num))
    }
}
