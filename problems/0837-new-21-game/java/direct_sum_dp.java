class Solution {
    public double new21Game(int n, int k, int maxPts) {
        if (k == 0) {
            return 1.0;
        }
        int top = k - 1 + maxPts; // the highest score the game can end with
        double[] prob = new double[top + 1];
        prob[0] = 1.0;
        for (int i = 1; i <= top; i++) {
            double sum = 0;
            // the previous score j was below k (a card was drawn) and within maxPts of i
            for (int j = Math.max(0, i - maxPts); j < Math.min(i, k); j++) {
                sum += prob[j];
            }
            prob[i] = sum / maxPts;
        }
        double res = 0;
        for (int i = k; i <= Math.min(n, top); i++) {
            res += prob[i];
        }
        return res;
    }
}
