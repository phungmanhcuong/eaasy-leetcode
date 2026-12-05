class Solution {
    public double new21Game(int n, int k, int maxPts) {
        if (k == 0 || n >= k - 1 + maxPts) {
            return 1.0; // no draw, or even the highest possible final score is within n
        }
        double[] prob = new double[n + 1]; // prob[i]: probability of having exactly i points at some moment
        prob[0] = 1.0;
        double window = 1.0; // sum of prob[j] over the scores j < k from which i can be reached in one draw
        double res = 0.0;
        for (int i = 1; i <= n; i++) {
            prob[i] = window / maxPts;
            if (i < k) {
                window += prob[i]; // from i another card is drawn
            } else {
                res += prob[i]; // the game stops at i, and i <= n
            }
            if (i >= maxPts) {
                window -= prob[i - maxPts]; // too far back to reach i + 1 (it was added: i - maxPts < k here)
            }
        }
        return res;
    }
}
