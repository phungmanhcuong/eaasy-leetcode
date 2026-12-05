class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int dr = Math.abs(source[0] - target[0]);
        int dc = Math.abs(source[1] - target[1]);
        if (dr == 0 && dc == 0) {
            return 0;
        }
        if (dr == 0 || dc == 0 || dr == dc) {
            return 1; // same row, column or diagonal
        }
        return 2; // e.g. along the row, then along the column
    }
}
