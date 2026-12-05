class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        int users = languages.length;
        boolean[][] knows = new boolean[users + 1][n + 1];
        for (int u = 0; u < users; u++) {
            for (int l : languages[u]) {
                knows[u + 1][l] = true;
            }
        }
        Set<Integer> stuck = new HashSet<>(); // users in a friendship with no shared language
        for (int[] f : friendships) {
            boolean shared = false;
            for (int l = 1; l <= n && !shared; l++) {
                shared = knows[f[0]][l] && knows[f[1]][l];
            }
            if (!shared) {
                stuck.add(f[0]);
                stuck.add(f[1]);
            }
        }
        int best = stuck.size();
        for (int l = 1; l <= n; l++) { // teach language l to every stuck user who lacks it
            int teach = 0;
            for (int u : stuck) {
                if (!knows[u][l]) {
                    teach++;
                }
            }
            best = Math.min(best, teach);
        }
        return best;
    }
}
