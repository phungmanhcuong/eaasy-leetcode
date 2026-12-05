class Solution {
    public int numSquares(int n) {
        if (isSquare(n)) {
            return 1;
        }
        for (int a = 1; a * a <= n; a++) {
            if (isSquare(n - a * a)) {
                return 2;
            }
        }
        int m = n;
        while (m % 4 == 0) {
            m /= 4; // remove factors of 4
        }
        return m % 8 == 7 ? 4 : 3; // Legendre: exactly the numbers 4^a (8b + 7) need four squares
    }

    private boolean isSquare(int x) {
        int r = (int) Math.sqrt(x);
        while (r * r > x) {
            r--;
        }
        while ((r + 1) * (r + 1) <= x) {
            r++;
        }
        return r * r == x;
    }
}
