class Solution {
    public int catMouseGame(int[][] graph) {
        int n = graph.length;
        // state (mouse, cat, turn): turn 0 = the mouse moves next, 1 = the cat moves next
        int[][][] result = new int[n][n][2]; // 0 = unknown (a draw if it stays so), 1 = mouse wins, 2 = cat wins
        int[][][] moves = new int[n][n][2]; // moves of the player to move that are not yet known to be losing
        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                moves[m][c][0] = graph[m].length;
                moves[m][c][1] = graph[c].length;
                for (int x : graph[c]) {
                    if (x == 0) {
                        moves[m][c][1]--; // the cat may not enter the hole
                    }
                }
            }
        }
        Deque<int[]> queue = new ArrayDeque<>();
        for (int c = 1; c < n; c++) {
            for (int t = 0; t < 2; t++) {
                result[0][c][t] = 1; // the mouse is in the hole
                queue.add(new int[] {0, c, t});
                result[c][c][t] = 2; // the cat is on the mouse
                queue.add(new int[] {c, c, t});
            }
        }
        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int m = s[0];
            int c = s[1];
            int t = s[2];
            int res = result[m][c][t];
            // the states from which one move leads here: the other player moved last
            if (t == 0) { // the cat moved last, from some cell next to c
                for (int pc : graph[c]) {
                    if (pc != 0) {
                        update(m, pc, 1, res, result, moves, queue);
                    }
                }
            } else { // the mouse moved last, from some cell next to m
                for (int pm : graph[m]) {
                    update(pm, c, 0, res, result, moves, queue);
                }
            }
        }
        return result[1][2][0];
    }

    private void update(int m, int c, int t, int childResult, int[][][] result, int[][][] moves, Deque<int[]> queue) {
        if (result[m][c][t] != 0) {
            return;
        }
        int mover = t == 0 ? 1 : 2; // who moves in this state
        if (childResult == mover) {
            result[m][c][t] = mover; // a winning move exists
        } else if (--moves[m][c][t] == 0) {
            result[m][c][t] = childResult; // every move loses
        } else {
            return;
        }
        queue.add(new int[] {m, c, t});
    }
}
