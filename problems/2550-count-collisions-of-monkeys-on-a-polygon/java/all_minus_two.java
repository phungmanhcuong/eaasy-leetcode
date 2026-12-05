class Solution {
    public int monkeyMove(int n) {
        final long mod = 1_000_000_007;
        long result = 1;
        long base = 2;
        for (long e = n; e > 0; e >>= 1, base = base * base % mod) { // fast power: 2^n
            if ((e & 1) == 1) {
                result = result * base % mod;
            }
        }
        return (int) ((result - 2 + mod) % mod); // everyone clockwise or everyone counterclockwise
    }
}
