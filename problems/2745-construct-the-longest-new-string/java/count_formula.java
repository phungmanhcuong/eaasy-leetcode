class Solution {
    public int longestString(int x, int y, int z) {
        int pieces = 2 * Math.min(x, y) + (x != y ? 1 : 0) + z; // AA and BB take turns; all AB fit
        return pieces * 2; // each piece has 2 letters
    }
}
