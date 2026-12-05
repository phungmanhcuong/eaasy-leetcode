class Solution {
    public int minimumOneBitOperations(int n) {
        int steps = 0;
        while (n > 0) {
            steps ^= n; // XOR of n, n >> 1, n >> 2, ... turns a Gray code back into its position
            n >>= 1;
        }
        return steps;
    }
}
