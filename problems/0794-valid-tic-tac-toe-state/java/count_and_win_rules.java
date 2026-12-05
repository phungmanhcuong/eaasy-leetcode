class Solution {
    public boolean validTicTacToe(String[] board) {
        int xs = 0;
        int os = 0;
        for (String row : board) {
            for (char c : row.toCharArray()) {
                if (c == 'X') {
                    xs++;
                } else if (c == 'O') {
                    os++;
                }
            }
        }
        if (os > xs || xs > os + 1) {
            return false; // X moves first and the players alternate
        }
        boolean xWins = wins(board, 'X');
        boolean oWins = wins(board, 'O');
        if (xWins && xs != os + 1) {
            return false; // the game ended with X's move
        }
        if (oWins && xs != os) {
            return false; // the game ended with O's move
        }
        return true; // both winning at once is excluded by the two conditions above
    }

    private boolean wins(String[] b, char p) {
        for (int i = 0; i < 3; i++) {
            if (b[i].charAt(0) == p && b[i].charAt(1) == p && b[i].charAt(2) == p) {
                return true; // row i
            }
            if (b[0].charAt(i) == p && b[1].charAt(i) == p && b[2].charAt(i) == p) {
                return true; // column i
            }
        }
        return b[1].charAt(1) == p
                && ((b[0].charAt(0) == p && b[2].charAt(2) == p) || (b[0].charAt(2) == p && b[2].charAt(0) == p));
    }
}
