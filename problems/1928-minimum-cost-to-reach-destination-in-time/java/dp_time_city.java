class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        int n = passingFees.length;
        final int none = Integer.MAX_VALUE / 2;
        int[][] best = new int[maxTime + 1][n]; // best[t][v]: cheapest fees to be in city v at exactly time t
        for (int[] row : best) {
            Arrays.fill(row, none);
        }
        best[0][0] = passingFees[0];
        for (int t = 1; t <= maxTime; t++) {
            for (int[] e : edges) { // roads go both ways
                int a = e[0];
                int b = e[1];
                int time = e[2];
                if (time > t) {
                    continue;
                }
                if (best[t - time][a] < none) {
                    best[t][b] = Math.min(best[t][b], best[t - time][a] + passingFees[b]);
                }
                if (best[t - time][b] < none) {
                    best[t][a] = Math.min(best[t][a], best[t - time][b] + passingFees[a]);
                }
            }
        }
        int answer = none;
        for (int t = 0; t <= maxTime; t++) {
            answer = Math.min(answer, best[t][n - 1]);
        }
        return answer == none ? -1 : answer;
    }
}
