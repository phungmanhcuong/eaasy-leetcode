class Solution {
    public int diagonalPrime(int[][] nums) {
        int n = nums.length;
        int best = 0;
        for (int i = 0; i < n; i++) {
            for (int x : new int[] {nums[i][i], nums[i][n - 1 - i]}) { // both diagonals
                if (x > best && isPrime(x)) {
                    best = x;
                }
            }
        }
        return best;
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int d = 2; (long) d * d <= x; d++) {
            if (x % d == 0) {
                return false;
            }
        }
        return true;
    }
}
