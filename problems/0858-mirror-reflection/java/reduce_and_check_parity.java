class Solution {
    public int mirrorReflection(int p, int q) {
        int g = gcd(p, q);
        int m = q / g; // room heights travelled (in units of p) when a corner is first reached: m * p = k * q
        int k = p / g; // number of wall-to-wall crossings
        if (k % 2 == 0) {
            return 2; // an even number of crossings ends on the left wall: only receptor 2 is there
        }
        return m % 2 == 0 ? 0 : 1; // on the right wall: bottom (even height) or top (odd height)
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
