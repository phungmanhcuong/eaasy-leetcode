class Solution {
    public int divisibleGame(int[] nums) {
        TreeSet<Integer> primes = new TreeSet<>();
        for (int x : nums) {
            int v = x;
            for (int p = 2; (long) p * p <= v; p++) {
                if (v % p == 0) {
                    primes.add(p);
                    while (v % p == 0) {
                        v /= p;
                    }
                }
            }
            if (v > 1) {
                primes.add(v);
            }
        }
        for (int p = 2; ; p++) { // the smallest prime dividing no number: every number goes to Bob
            if (isPrime(p) && !primes.contains(p)) {
                primes.add(p);
                break;
            }
        }
        long bestDiff = Long.MIN_VALUE;
        long bestK = 0;
        for (int p : primes) { // increasing, so the first best is the smallest
            long cur = 0;
            long best = Long.MIN_VALUE;
            for (int x : nums) {
                long v = x % p == 0 ? x : -x;
                cur = Math.max(cur, 0) + v; // Kadane
                best = Math.max(best, cur);
            }
            if (best > bestDiff) {
                bestDiff = best;
                bestK = p;
            }
        }
        final long mod = 1_000_000_007L;
        return (int) (((bestDiff % mod + mod) % mod) * bestK % mod);
    }

    private boolean isPrime(int p) {
        for (int d = 2; d * d <= p; d++) {
            if (p % d == 0) {
                return false;
            }
        }
        return p >= 2;
    }
}
