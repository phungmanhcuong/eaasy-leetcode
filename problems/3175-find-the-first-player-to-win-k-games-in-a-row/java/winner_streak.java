class Solution {
    public int findWinningPlayer(int[] skills, int k) {
        int winner = 0;
        int streak = 0;
        for (int i = 1; i < skills.length; i++) {
            if (skills[i] > skills[winner]) {
                winner = i; // the new player wins this game
                streak = 1;
            } else {
                streak++;
            }
            if (streak == k) {
                return winner;
            }
        }
        return winner; // the strongest player; it wins every game from now on
    }
}
