class Solution {
    public int smallestValue(int n) {
        while (true) {
            int sum = 0;
            int x = n;
            for (int p = 2; p * p <= x; p++) {
                while (x % p == 0) {
                    sum += p; // each prime factor counts as often as it divides n
                    x /= p;
                }
            }
            if (x > 1) {
                sum += x;
            }
            if (sum == n) {
                return n; // nothing changes any more
            }
            n = sum;
        }
    }
}
