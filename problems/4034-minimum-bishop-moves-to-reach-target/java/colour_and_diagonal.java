class Solution {
    public int minBishopMoves(int[] source, int[] target) {
        int dr = Math.abs(source[0] - target[0]);
        int dc = Math.abs(source[1] - target[1]);
        if ((dr + dc) % 2 != 0) {
            return -1; // different colours
        }
        return dr == dc ? 1 : 2; // same diagonal, or through a square both diagonals reach
    }
}
