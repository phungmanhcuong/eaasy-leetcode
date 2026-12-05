class Solution {
    private int[] coins;
    private Integer[][] memo;

    public int change(int amount, int[] coins) {
        this.coins = coins;
        memo = new Integer[coins.length][amount + 1];
        return count(0, amount);
    }

    /** Combinations that sum to `left` using only the coins from index i on. */
    private int count(int i, int left) {
        if (left == 0) {
            return 1;
        }
        if (i == coins.length) {
            return 0;
        }
        if (memo[i][left] != null) {
            return memo[i][left];
        }
        int res = count(i + 1, left); // no (more) coins of this type
        if (coins[i] <= left) {
            res += count(i, left - coins[i]); // one more coin of this type; the type stays available
        }
        memo[i][left] = res;
        return res;
    }
}
