class Solution {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] best = new long[n + 1]; // best[i]: most points from question i onwards
        for (int i = n - 1; i >= 0; i--) {
            int next = Math.min(n, i + questions[i][1] + 1); // the first question you may answer after solving i
            best[i] = Math.max(best[i + 1], questions[i][0] + best[next]);
        }
        return best[0];
    }
}
