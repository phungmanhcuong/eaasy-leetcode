class Solution {
    public boolean canWinNim(int n) {
        return n % 4 != 0; // from a multiple of 4 every move leaves a non-multiple; the opponent restores it
    }
}
