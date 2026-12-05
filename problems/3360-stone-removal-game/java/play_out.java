class Solution {
    public boolean canAliceWin(int n) {
        int take = 10;
        boolean aliceTurn = true;
        while (n >= take) { // the current player can move
            n -= take;
            take--;
            aliceTurn = !aliceTurn;
        }
        return !aliceTurn; // the player to move is stuck and loses
    }
}
