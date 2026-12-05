class Solution {
    public long sumOfLargestPrimes(String s) {
        TreeSet<Long> primes = new TreeSet<>(); // different primes only
        for (int i = 0; i < s.length(); i++) {
            long v = 0;
            for (int j = i; j < s.length(); j++) {
                v = v * 10 + (s.charAt(j) - '0'); // leading zeros do not change the value
                if (isPrime(v)) {
                    primes.add(v);
                }
            }
        }
        long sum = 0;
        for (int t = 0; t < 3 && !primes.isEmpty(); t++) {
            sum += primes.pollLast(); // the largest left
        }
        return sum;
    }

    private boolean isPrime(long v) {
        if (v < 2) {
            return false;
        }
        for (long d = 2; d * d <= v; d++) {
            if (v % d == 0) {
                return false;
            }
        }
        return true;
    }
}
