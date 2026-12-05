class Solution {
    public boolean winnerSquareGame(int n) {
        boolean[] win = new boolean[n + 1]; // win[i]: the player to move with i stones left wins
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                if (!win[i - j * j]) {
                    win[i] = true; // this move leaves the opponent in a losing position
                    break;
                }
            }
        }
        return win[n];
    }
}
