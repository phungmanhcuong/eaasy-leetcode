class Solution {
    private String s;
    private int[][] memo;

    public int strangePrinter(String s) {
        this.s = s;
        int n = s.length();
        memo = new int[n][n];
        return turns(0, n - 1);
    }

    private int turns(int i, int j) {
        if (i == j) {
            return 1;
        }
        if (memo[i][j] != 0) {
            return memo[i][j];
        }
        int best;
        if (s.charAt(i) == s.charAt(j)) {
            best = turns(i, j - 1); // the turn that prints s[i] can run to j at no cost
        } else {
            best = Integer.MAX_VALUE;
            for (int k = i; k < j; k++) {
                best = Math.min(best, turns(i, k) + turns(k + 1, j));
            }
        }
        memo[i][j] = best;
        return best;
    }
}
