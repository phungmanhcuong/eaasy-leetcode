class Solution {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false; // ugly numbers are positive
        }
        for (int p : new int[] {2, 3, 5}) {
            while (n % p == 0) {
                n /= p; // remove every factor p
            }
        }
        return n == 1; // anything left has a prime factor other than 2, 3, 5
    }
}
