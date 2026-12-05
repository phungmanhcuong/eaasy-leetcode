class Solution {
    public String winningPlayer(int x, int y) {
        int turns = Math.min(x, y / 4); // each turn uses one 75-coin and four 10-coins
        return turns % 2 == 1 ? "Alice" : "Bob"; // the player who cannot move loses
    }
}
