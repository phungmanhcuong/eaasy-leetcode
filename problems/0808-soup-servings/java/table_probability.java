class Solution {
    public double soupServings(int n) {
        if (n >= 4800) {
            return 1.0;
        }
        int units = (n + 24) / 25;
        double[][] p = new double[units + 1][units + 1];
        for (int a = 0; a <= units; a++) {
            for (int b = 0; b <= units; b++) {
                if (a == 0 && b == 0) {
                    p[a][b] = 0.5;
                } else if (a == 0) {
                    p[a][b] = 1.0;
                } else if (b == 0) {
                    p[a][b] = 0.0;
                } else {
                    // indices below zero mean "empty": clamp them to 0
                    p[a][b] = 0.25 * (p[Math.max(a - 4, 0)][b] + p[Math.max(a - 3, 0)][Math.max(b - 1, 0)]
                            + p[Math.max(a - 2, 0)][Math.max(b - 2, 0)] + p[a - 1][Math.max(b - 3, 0)]);
                }
            }
        }
        return p[units][units];
    }
}
