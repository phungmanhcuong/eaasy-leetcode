class Solution {
    public int minSteps(int n) {
        int steps = 0;
        for (int p = 2; p * p <= n; p++) {
            while (n % p == 0) {
                steps += p; // multiplying the length by p costs one copy and p - 1 pastes
                n /= p;
            }
        }
        if (n > 1) {
            steps += n; // the remaining prime factor
        }
        return steps;
    }
}
