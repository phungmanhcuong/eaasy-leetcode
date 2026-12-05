class Solution {
    public int minDifficulty(int[] jobDifficulty, int d) {
        int n = jobDifficulty.length;
        if (n < d) {
            return -1; // every day needs at least one job
        }
        final int inf = Integer.MAX_VALUE / 2;
        int[] best = new int[n + 1]; // best[i]: least difficulty for the first i jobs, using the days so far
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int day = 1; day <= d; day++) {
            int[] next = new int[n + 1];
            Arrays.fill(next, inf);
            for (int i = day; i <= n; i++) {
                int hardest = 0;
                for (int j = i; j >= day; j--) { // today does jobs j-1 .. i-1
                    hardest = Math.max(hardest, jobDifficulty[j - 1]);
                    next[i] = Math.min(next[i], best[j - 1] + hardest);
                }
            }
            best = next;
        }
        return best[n];
    }
}
