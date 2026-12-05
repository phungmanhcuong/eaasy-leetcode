class Solution {
    public double nthPersonGetsNthSeat(int n) {
        if (n == 1) {
            return 1.0;
        }
        double sum = 0; // f(2) + ... + f(m - 1)
        double f = 0;
        for (int m = 2; m <= n; m++) {
            // the first passenger takes the own seat (1/m), the last seat (1/m, failure),
            // or the seat of passenger k, which leaves the same problem with m - k + 1 passengers
            f = (1 + sum) / m;
            sum += f;
        }
        return f;
    }
}
