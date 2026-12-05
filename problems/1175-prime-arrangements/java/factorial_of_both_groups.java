class Solution {
    public int numPrimeArrangements(int n) {
        final long mod = 1_000_000_007;
        boolean[] composite = new boolean[n + 1];
        int primes = 0;
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes++;
                for (int j = 2 * i; j <= n; j += i) {
                    composite[j] = true;
                }
            }
        }
        long result = 1;
        for (int k = 2; k <= primes; k++) {
            result = result * k % mod; // arrangements of the primes on the prime indices
        }
        for (int k = 2; k <= n - primes; k++) {
            result = result * k % mod; // arrangements of the other numbers on the other indices
        }
        return (int) result;
    }
}
