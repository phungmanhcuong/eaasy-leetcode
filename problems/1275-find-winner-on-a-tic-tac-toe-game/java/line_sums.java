class Solution {
    public String tictactoe(int[][] moves) {
        int[] rows = new int[3];
        int[] cols = new int[3];
        int diagonal = 0;
        int antiDiagonal = 0;
        for (int i = 0; i < moves.length; i++) {
            int mark = i % 2 == 0 ? 1 : -1; // A plays first
            int r = moves[i][0];
            int c = moves[i][1];
            rows[r] += mark;
            cols[c] += mark;
            if (r == c) {
                diagonal += mark;
            }
            if (r + c == 2) {
                antiDiagonal += mark;
            }
            if (Math.abs(rows[r]) == 3 || Math.abs(cols[c]) == 3 || Math.abs(diagonal) == 3 || Math.abs(antiDiagonal) == 3) {
                return mark == 1 ? "A" : "B"; // three of the same mark on one line
            }
        }
        return moves.length == 9 ? "Draw" : "Pending";
    }
}
