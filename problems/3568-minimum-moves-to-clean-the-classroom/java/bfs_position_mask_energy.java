class Solution {
    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();
        int[][] litterId = new int[m][n];
        int litter = 0;
        int sr = 0;
        int sc = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                litterId[i][j] = -1;
                char ch = classroom[i].charAt(j);
                if (ch == 'L') {
                    litterId[i][j] = litter++;
                } else if (ch == 'S') {
                    sr = i;
                    sc = j;
                }
            }
        }
        int full = (1 << litter) - 1;
        if (full == 0) {
            return 0;
        }
        int[][][] bestEnergy = new int[m][n][1 << litter]; // most energy seen at this state (-1: never)
        for (int[][] a : bestEnergy) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        Deque<int[]> queue = new ArrayDeque<>(); // {row, col, mask, energy}
        queue.add(new int[] {sr, sc, 0, energy});
        bestEnergy[sr][sc][0] = energy;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int moves = 1; !queue.isEmpty(); moves++) { // one BFS level per move
            for (int size = queue.size(); size > 0; size--) {
                int[] cur = queue.poll();
                if (cur[3] == 0) {
                    continue; // no energy left to move
                }
                for (int[] d : dirs) {
                    int a = cur[0] + d[0];
                    int b = cur[1] + d[1];
                    if (a < 0 || a >= m || b < 0 || b >= n || classroom[a].charAt(b) == 'X') {
                        continue;
                    }
                    int e = classroom[a].charAt(b) == 'R' ? energy : cur[3] - 1; // reset spot refills
                    int mask = cur[2];
                    if (litterId[a][b] >= 0) {
                        mask |= 1 << litterId[a][b];
                    }
                    if (mask == full) {
                        return moves;
                    }
                    if (e > bestEnergy[a][b][mask]) { // only worth it with more energy
                        bestEnergy[a][b][mask] = e;
                        queue.add(new int[] {a, b, mask, e});
                    }
                }
            }
        }
        return -1;
    }
}
