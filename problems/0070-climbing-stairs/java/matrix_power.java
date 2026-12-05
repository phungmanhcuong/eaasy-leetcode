class Solution {
    public int climbStairs(int n) {
        // [ways(k+1), ways(k)] = M^k applied to [1, 1] with M = [[1, 1], [1, 0]], so ways(n) = (M^n)[0][0]
        long[][] result = {{1, 0}, {0, 1}}; // identity
        long[][] base = {{1, 1}, {1, 0}};
        for (int e = n; e > 0; e >>= 1) {
            if ((e & 1) == 1) {
                result = multiply(result, base);
            }
            base = multiply(base, base);
        }
        return (int) result[0][0];
    }

    private long[][] multiply(long[][] a, long[][] b) {
        return new long[][] {
            {a[0][0] * b[0][0] + a[0][1] * b[1][0], a[0][0] * b[0][1] + a[0][1] * b[1][1]},
            {a[1][0] * b[0][0] + a[1][1] * b[1][0], a[1][0] * b[0][1] + a[1][1] * b[1][1]}
        };
    }
}
