class Solution {
    public int minMoves(String[] matrix) {
        int m = matrix.length;
        int n = matrix[0].length();
        List<List<int[]>> portals = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            portals.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = matrix[i].charAt(j);
                if (Character.isUpperCase(ch)) {
                    portals.get(ch - 'A').add(new int[] {i, j});
                }
            }
        }
        int[][] dist = new int[m][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        boolean[] used = new boolean[26]; // each letter's portal works once
        Deque<int[]> dq = new ArrayDeque<>();
        dist[0][0] = 0;
        dq.add(new int[] {0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int i = cur[0];
            int j = cur[1];
            int d = dist[i][j];
            if (i == m - 1 && j == n - 1) {
                return d;
            }
            char ch = matrix[i].charAt(j);
            if (Character.isUpperCase(ch) && !used[ch - 'A']) {
                used[ch - 'A'] = true;
                for (int[] p : portals.get(ch - 'A')) {
                    if (dist[p[0]][p[1]] > d) {
                        dist[p[0]][p[1]] = d; // free move: front of the deque
                        dq.addFirst(p);
                    }
                }
            }
            for (int[] dir : dirs) {
                int a = i + dir[0];
                int b = j + dir[1];
                if (a >= 0 && a < m && b >= 0 && b < n && matrix[a].charAt(b) != '#' && dist[a][b] > d + 1) {
                    dist[a][b] = d + 1; // normal step: back of the deque
                    dq.addLast(new int[] {a, b});
                }
            }
        }
        return -1;
    }
}
