class Solution {
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;
        int[] top = new int[61];
        int[] bottom = new int[61];
        int[] left = new int[61];
        int[] right = new int[61];
        Arrays.fill(top, m);
        Arrays.fill(left, n);
        Arrays.fill(bottom, -1);
        Arrays.fill(right, -1);
        for (int r = 0; r < m; r++) { // the rectangle each colour must have covered
            for (int c = 0; c < n; c++) {
                int col = targetGrid[r][c];
                top[col] = Math.min(top[col], r);
                bottom[col] = Math.max(bottom[col], r);
                left[col] = Math.min(left[col], c);
                right[col] = Math.max(right[col], c);
            }
        }
        boolean[][] before = new boolean[61][61]; // before[a][b]: a was printed before b
        int[] inDegree = new int[61];
        for (int a = 1; a <= 60; a++) {
            for (int r = top[a]; r <= bottom[a]; r++) {
                for (int c = left[a]; c <= right[a]; c++) {
                    int b = targetGrid[r][c];
                    if (b != a && !before[a][b]) {
                        before[a][b] = true; // b covers part of a's rectangle, so b came later
                        inDegree[b]++;
                    }
                }
            }
        }
        Deque<Integer> ready = new ArrayDeque<>(); // topological sort: colours with nothing left before them
        for (int a = 1; a <= 60; a++) {
            if (inDegree[a] == 0) {
                ready.add(a);
            }
        }
        int done = 0;
        while (!ready.isEmpty()) {
            int a = ready.poll();
            done++;
            for (int b = 1; b <= 60; b++) {
                if (before[a][b] && --inDegree[b] == 0) {
                    ready.add(b);
                }
            }
        }
        return done == 60; // every colour could be placed in some order: no cycle
    }
}
