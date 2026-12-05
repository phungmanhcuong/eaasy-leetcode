class Solution {
    private double[][] memo;
    private boolean[][] done;

    public double soupServings(int n) {
        if (n >= 4800) {
            return 1.0; // the answer is within 10^-5 of 1 from here on
        }
        int units = (n + 24) / 25; // 25 ml units, rounded up: a partial unit behaves like a full one
        memo = new double[units + 1][units + 1];
        done = new boolean[units + 1][units + 1];
        return prob(units, units);
    }

    /** P(A empties first) + half of P(both empty together), with a and b units left. */
    private double prob(int a, int b) {
        if (a <= 0 && b <= 0) {
            return 0.5;
        }
        if (a <= 0) {
            return 1.0;
        }
        if (b <= 0) {
            return 0.0;
        }
        if (done[a][b]) {
            return memo[a][b];
        }
        // the four servings in units: (4, 0), (3, 1), (2, 2), (1, 3)
        double p = 0.25 * (prob(a - 4, b) + prob(a - 3, b - 1) + prob(a - 2, b - 2) + prob(a - 1, b - 3));
        done[a][b] = true;
        memo[a][b] = p;
        return p;
    }
}
