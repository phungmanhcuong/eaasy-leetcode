class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += cardPoints[i]; // start: all k cards from the left
        }
        int best = sum;
        for (int i = 1; i <= k; i++) {
            // one card fewer from the left, one more from the right
            sum += cardPoints[n - i] - cardPoints[k - i];
            best = Math.max(best, sum);
        }
        return best;
    }
}
