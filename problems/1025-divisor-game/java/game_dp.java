class Solution {
    public boolean divisorGame(int n) {
        boolean[] wins = new boolean[n + 1]; // wins[m]: the player to move with number m wins
        for (int m = 2; m <= n; m++) {
            for (int x = 1; x * x <= m && !wins[m]; x++) {
                if (m % x != 0) {
                    continue;
                }
                // both x and m / x are divisors; a divisor must be smaller than m itself
                wins[m] = !wins[m - x] || (x > 1 && !wins[m - m / x]);
            }
        }
        return wins[n];
    }
}
