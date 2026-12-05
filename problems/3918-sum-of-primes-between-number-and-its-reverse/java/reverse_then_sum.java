class Solution {
    public int sumOfPrimesInRange(int n) {
        int r = 0;
        for (int x = n; x > 0; x /= 10) {
            r = r * 10 + x % 10; // digits in reverse order
        }
        int lo = Math.min(n, r);
        int hi = Math.max(n, r);
        int total = 0;
        for (int v = lo; v <= hi; v++) {
            if (isPrime(v)) {
                total += v;
            }
        }
        return total;
    }

    private boolean isPrime(int v) {
        if (v < 2) {
            return false;
        }
        for (int d = 2; d * d <= v; d++) {
            if (v % d == 0) {
                return false;
            }
        }
        return true;
    }
}
