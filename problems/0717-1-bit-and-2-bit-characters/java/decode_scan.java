class Solution {
    public boolean isOneBitCharacter(int[] bits) {
        int i = 0;
        while (i < bits.length - 1) {
            i += bits[i] == 1 ? 2 : 1; // a leading 1 always takes the next bit with it
        }
        return i == bits.length - 1; // the scan stopped exactly on the last 0: it is a character of its own
    }
}
