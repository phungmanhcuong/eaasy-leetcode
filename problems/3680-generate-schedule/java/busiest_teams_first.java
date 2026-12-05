class Solution {
    public int[][] generateSchedule(int n) {
        if (n < 5) {
            return new int[0][]; // the last two teams would have to play every other day
        }
        boolean[][] played = new boolean[n][n]; // played[a][b]: a hosted b already
        int[] left = new int[n]; // matches each team still has to play
        Arrays.fill(left, 2 * (n - 1));
        int total = n * (n - 1);
        int[][] res = new int[total][];
        int lastA = -1;
        int lastB = -1;
        for (int day = 0; day < total; day++) {
            int bestA = -1;
            int bestB = -1;
            int bestScore = -1;
            for (int a = 0; a < n; a++) {
                if (a == lastA || a == lastB) {
                    continue; // a played yesterday
                }
                for (int b = 0; b < n; b++) {
                    if (b == a || b == lastA || b == lastB || played[a][b]) {
                        continue;
                    }
                    int score = left[a] + left[b]; // busiest teams first
                    if (score > bestScore) {
                        bestScore = score;
                        bestA = a;
                        bestB = b;
                    }
                }
            }
            if (bestA == -1) {
                return new int[0][]; // stuck (does not happen for n >= 5)
            }
            played[bestA][bestB] = true;
            left[bestA]--;
            left[bestB]--;
            res[day] = new int[] {bestA, bestB};
            lastA = bestA;
            lastB = bestB;
        }
        return res;
    }
}
