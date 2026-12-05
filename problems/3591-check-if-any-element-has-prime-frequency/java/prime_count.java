class Solution {
    public boolean checkPrimeFrequency(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        for (int c : count.values()) {
            if (isPrime(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean isPrime(int c) {
        if (c < 2) {
            return false;
        }
        for (int d = 2; d * d <= c; d++) {
            if (c % d == 0) {
                return false;
            }
        }
        return true;
    }
}
