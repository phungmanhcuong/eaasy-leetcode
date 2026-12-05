class Solution {
    private int[] balls;
    private int half;
    private double good;
    private double all;

    public double getProbability(int[] balls) {
        this.balls = balls;
        int total = 0;
        for (int b : balls) {
            total += b;
        }
        half = total / 2;
        split(0, 0, 0, 0, 1.0);
        return good / all;
    }

    /** Colour i next; box 1 has `taken` balls so far; `colours1/2`: different colours in each box. */
    private void split(int i, int taken, int colours1, int colours2, double ways) {
        if (taken > half) {
            return;
        }
        if (i == balls.length) {
            if (taken == half) {
                all += ways;
                if (colours1 == colours2) {
                    good += ways;
                }
            }
            return;
        }
        for (int put = 0; put <= balls[i]; put++) { // balls of colour i that go to box 1
            split(i + 1, taken + put,
                colours1 + (put > 0 ? 1 : 0), colours2 + (put < balls[i] ? 1 : 0),
                ways * choose(balls[i], put)); // which of the same-coloured balls go to box 1
        }
    }

    private double choose(int n, int k) {
        double r = 1;
        for (int i = 1; i <= k; i++) {
            r = r * (n - k + i) / i;
        }
        return r;
    }
}
