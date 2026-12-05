class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int[][] env = envelopes.clone();
        Arrays.sort(env, (a, b) -> Integer.compare(a[0], b[0]));
        int n = env.length;
        int[] best = new int[n]; // best[i]: longest chain whose outermost envelope is i
        int res = 0;
        for (int i = 0; i < n; i++) {
            best[i] = 1;
            for (int j = 0; j < i; j++) {
                if (env[j][0] < env[i][0] && env[j][1] < env[i][1]) {
                    best[i] = Math.max(best[i], best[j] + 1);
                }
            }
            res = Math.max(res, best[i]);
        }
        return res;
    }
}
