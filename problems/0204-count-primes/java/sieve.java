class Solution {
    public int countPrimes(int n) {
        if (n < 3) {
            return 0;
        }
        boolean[] composite = new boolean[n];
        int count = 0;
        for (int p = 2; p < n; p++) {
            if (composite[p]) {
                continue;
            }
            count++; // p was never crossed out: it is prime
            // multiples below p * p were crossed out by smaller primes; long: p * p can pass the int range
            for (long m = (long) p * p; m < n; m += p) {
                composite[(int) m] = true;
            }
        }
        return count;
    }
}
