class Solution {
    public int smallestNumber(int n, int t) {
        for (int x = n; ; x++) {
            int product = 1;
            for (int v = x; v > 0; v /= 10) {
                product *= v % 10;
            }
            if (product % t == 0) {
                return x; // a 0 digit makes the product 0, which always works
            }
        }
    }
}
