class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        long[] ugly = new long[n];
        ugly[0] = 1;
        int[] idx = new int[k]; // ugly[idx[j]] * primes[j] is the next candidate of prime j
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                next = Math.min(next, ugly[idx[j]] * primes[j]);
            }
            ugly[i] = next;
            for (int j = 0; j < k; j++) {
                if (ugly[idx[j]] * primes[j] == next) {
                    idx[j]++; // advance every prime that produced this value: no duplicates
                }
            }
        }
        return (int) ugly[n - 1];
    }
}
