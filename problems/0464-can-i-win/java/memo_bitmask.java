class Solution {
    private int max;
    private byte[] memo; // 0: unknown, 1: the player to move wins, 2: loses

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) {
            return true;
        }
        max = maxChoosableInteger;
        if (max * (max + 1) / 2 < desiredTotal) {
            return false; // even all numbers together do not reach the total: nobody wins
        }
        memo = new byte[1 << max];
        return wins(0, desiredTotal);
    }

    /** Can the player to move force a win when the numbers in `used` are gone and `remaining` is still needed? */
    private boolean wins(int used, int remaining) {
        if (memo[used] != 0) {
            return memo[used] == 1;
        }
        boolean res = false;
        for (int x = max; x >= 1 && !res; x--) {
            int bit = 1 << (x - 1);
            if ((used & bit) == 0) {
                // win at once, or move to a position that is lost for the opponent
                res = x >= remaining || !wins(used | bit, remaining - x);
            }
        }
        memo[used] = (byte) (res ? 1 : 2);
        return res;
    }
}
