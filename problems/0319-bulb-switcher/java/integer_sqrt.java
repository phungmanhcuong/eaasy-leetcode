class Solution {
    public int bulbSwitch(int n) {
        int r = (int) Math.sqrt(n);
        // guard against a floating-point result that is off by one
        while ((long) r * r > n) {
            r--;
        }
        while ((long) (r + 1) * (r + 1) <= n) {
            r++;
        }
        return r;
    }
}
