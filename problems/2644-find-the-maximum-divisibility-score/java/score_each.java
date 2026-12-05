class Solution {
    public int maxDivScore(int[] nums, int[] divisors) {
        int best = Integer.MAX_VALUE;
        int bestScore = -1;
        for (int d : divisors) {
            int score = 0;
            for (int x : nums) {
                if (x % d == 0) {
                    score++;
                }
            }
            if (score > bestScore || (score == bestScore && d < best)) { // ties: the smaller divisor
                bestScore = score;
                best = d;
            }
        }
        return best;
    }
}
