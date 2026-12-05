class Solution {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int[] diff = piles.clone(); // diff[i]: best (own - opponent) score on piles[i..j]; starts with j = i
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                // take the left pile (the rest is i+1..j) or the right pile (the rest is i..j-1);
                // afterwards the opponent is the one to move, so their best difference counts against us
                diff[i] = Math.max(piles[i] - diff[i + 1], piles[j] - diff[i]);
            }
        }
        return diff[0] > 0;
    }
}
