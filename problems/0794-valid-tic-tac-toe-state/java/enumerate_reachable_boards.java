class Solution {
    private static final int[][] LINES = {{0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}};
    private static final Set<String> REACHABLE = new HashSet<>();

    static {
        play("         ".toCharArray(), 'X'); // every position of every possible game, computed once
    }

    private static void play(char[] cells, char turn) {
        if (!REACHABLE.add(new String(cells))) {
            return;
        }
        if (won(cells, 'X') || won(cells, 'O')) {
            return; // the game is over: no further moves
        }
        for (int i = 0; i < 9; i++) {
            if (cells[i] == ' ') {
                cells[i] = turn;
                play(cells, turn == 'X' ? 'O' : 'X');
                cells[i] = ' ';
            }
        }
    }

    private static boolean won(char[] cells, char p) {
        for (int[] line : LINES) {
            if (cells[line[0]] == p && cells[line[1]] == p && cells[line[2]] == p) {
                return true;
            }
        }
        return false;
    }

    public boolean validTicTacToe(String[] board) {
        return REACHABLE.contains(String.join("", board));
    }
}
