class Solution {
    public int countPrimeSetBits(int left, int right) {
        // numbers up to 10^6 have at most 20 bits: only these primes can occur
        Set<Integer> primes = Set.of(2, 3, 5, 7, 11, 13, 17, 19);
        int count = 0;
        for (int x = left; x <= right; x++) {
            if (primes.contains(Integer.bitCount(x))) {
                count++;
            }
        }
        return count;
    }
}
