class Solution {
    public boolean canWinNim(int n) {
        // win1, win2, win3: can the player to move win with i - 1, i - 2, i - 3 stones?
        boolean win3 = false; // "-2 stones": treated as lost, so that it is never chosen
        boolean win2 = false; // "-1 stones"
        boolean win1 = false; // 0 stones: the player to move has lost (the opponent took the last stone)
        for (int i = 1; i <= n; i++) {
            // a position is winning if some move leads to a position that is losing for the opponent
            boolean win = !win1 || (i >= 2 && !win2) || (i >= 3 && !win3);
            win3 = win2;
            win2 = win1;
            win1 = win;
        }
        return win1;
    }
}
