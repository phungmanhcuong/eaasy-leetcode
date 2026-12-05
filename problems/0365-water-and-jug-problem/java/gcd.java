class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        if (target > x + y) {
            return false; // more than both jugs hold together
        }
        return target % gcd(x, y) == 0; // every reachable amount is a multiple of the gcd, and all of them are reachable
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
