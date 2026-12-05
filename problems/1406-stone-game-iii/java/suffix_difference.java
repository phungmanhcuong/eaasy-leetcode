class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        int[] best = new int[n + 1]; // best[i]: (player to move) - (other player) from stone i on
        for (int i = n - 1; i >= 0; i--) {
            best[i] = Integer.MIN_VALUE;
            int took = 0;
            for (int k = 1; k <= 3 && i + k <= n; k++) {
                took += stoneValue[i + k - 1];
                best[i] = Math.max(best[i], took - best[i + k]); // then the opponent is to move
            }
        }
        return best[0] > 0 ? "Alice" : best[0] < 0 ? "Bob" : "Tie";
    }
}
