class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int known = 0;
        for (int r : rolls) {
            known += r;
        }
        int need = mean * (rolls.length + n) - known; // what the missing rolls must add up to
        if (need < n || need > 6 * n) {
            return new int[0]; // each roll is between 1 and 6
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = need / n + (i < need % n ? 1 : 0); // as even as possible
        }
        return res;
    }
}
