class Solution {
    public int distinctPrimeFactors(int[] nums) {
        Set<Integer> primes = new HashSet<>();
        for (int x : nums) {
            for (int p = 2; p * p <= x; p++) {
                if (x % p == 0) {
                    primes.add(p);
                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }
            if (x > 1) {
                primes.add(x); // what is left is a prime
            }
        }
        return primes.size();
    }
}
