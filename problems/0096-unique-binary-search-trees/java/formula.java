class Solution {
    public int numTrees(int n) {
        long c = 1; // C(0)
        for (int k = 0; k < n; k++) {
            c = c * 2 * (2 * k + 1) / (k + 2); // C(k + 1) = C(k) * 2(2k + 1) / (k + 2); the division is exact
        }
        return (int) c;
    }
}
