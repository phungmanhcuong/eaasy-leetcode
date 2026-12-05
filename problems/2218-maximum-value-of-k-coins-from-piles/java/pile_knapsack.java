class Solution {
    public int maxValueOfCoins(List<List<Integer>> piles, int k) {
        int[] dp = new int[k + 1]; // dp[j]: best value with j coins from the piles seen so far
        for (List<Integer> pile : piles) {
            int[] next = dp.clone(); // taking 0 coins from this pile
            for (int j = 1; j <= k; j++) {
                int top = 0; // value of the top t coins
                for (int t = 1; t <= Math.min(j, pile.size()); t++) {
                    top += pile.get(t - 1);
                    next[j] = Math.max(next[j], dp[j - t] + top);
                }
            }
            dp = next;
        }
        return dp[k];
    }
}
