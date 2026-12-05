class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        int ones = 0;
        for (int i = bits.length - 2; i >= 0 && bits[i] == 1; i--) {
            ones++; // the block of ones directly before the last bit
        }
        return ones % 2 == 0; // they pair up among themselves; an odd one would take the final 0
    }
}
