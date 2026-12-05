class Solution {
    private static final int MOD = 1_000_000_007;
    private int[] group;
    private int[] profit;
    private Integer[][][] memo;

    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        this.group = group;
        this.profit = profit;
        memo = new Integer[group.length][n + 1][minProfit + 1];
        return count(0, n, minProfit);
    }

    /** Subsets of crimes i.. that fit in `members` and bring at least `need` more profit. */
    private int count(int i, int members, int need) {
        if (i == group.length) {
            return need == 0 ? 1 : 0;
        }
        if (memo[i][members][need] != null) {
            return memo[i][members][need];
        }
        int res = count(i + 1, members, need); // skip crime i
        if (group[i] <= members) {
            res = (res + count(i + 1, members - group[i], Math.max(0, need - profit[i]))) % MOD; // commit it
        }
        memo[i][members][need] = res;
        return res;
    }
}
