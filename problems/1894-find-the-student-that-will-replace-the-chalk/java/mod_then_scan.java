class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        long total = 0;
        for (int c : chalk) {
            total += c;
        }
        long left = k % total; // full rounds change nothing
        for (int i = 0; i < chalk.length; i++) {
            if (left < chalk[i]) {
                return i;
            }
            left -= chalk[i];
        }
        return -1; // never reached
    }
}
