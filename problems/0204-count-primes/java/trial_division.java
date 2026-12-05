class Solution {
    public int countPrimes(int n) {
        int count = 0;
        for (int x = 2; x < n; x++) {
            if (isPrime(x)) {
                count++;
            }
        }
        return count;
    }

    private boolean isPrime(int x) {
        for (int d = 2; (long) d * d <= x; d++) { // a composite number has a factor at most its square root
            if (x % d == 0) {
                return false;
            }
        }
        return true;
    }
}
