class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int mod = 1_000_000_007;
        // ways[m][p]: subsets of the crimes seen so far using exactly m members with profit p,
        // where p == minProfit stands for "minProfit or more"
        int[][] ways = new int[n + 1][minProfit + 1];
        ways[0][0] = 1;
        for (int c = 0; c < group.length; c++) {
            int g = group[c];
            int pr = profit[c];
            for (int m = n - g; m >= 0; m--) { // downwards in members: each crime is used at most once
                for (int p = minProfit; p >= 0; p--) {
                    if (ways[m][p] == 0) {
                        continue;
                    }
                    int np = Math.min(minProfit, p + pr); // profit beyond the requirement is all the same
                    ways[m + g][np] = (ways[m + g][np] + ways[m][p]) % mod;
                }
            }
        }
        int total = 0;
        for (int m = 0; m <= n; m++) {
            total = (total + ways[m][minProfit]) % mod;
        }
        return total;
    }
}
