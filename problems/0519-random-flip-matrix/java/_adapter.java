class Adapter {
    /**
     * args: [m, n]. Checks that flipping m * n times yields every cell exactly once, that reset allows the same again,
     * and (for at most 6 cells) that the first flip after a reset is uniform over the cells. Returns "ok".
     */
    static Object run(List<Object> args) {
        int m = ((Number) args.get(0)).intValue();
        int n = ((Number) args.get(1)).intValue();
        Solution sol = new Solution(m, n);
        for (int round = 0; round < 2; round++) {
            boolean[] seen = new boolean[m * n];
            for (int k = 0; k < m * n; k++) {
                int[] cell = sol.flip();
                if (cell == null || cell.length != 2 || cell[0] < 0 || cell[0] >= m || cell[1] < 0 || cell[1] >= n) {
                    return "flip returned a cell outside the matrix";
                }
                int id = cell[0] * n + cell[1];
                if (seen[id]) {
                    return "the cell " + Arrays.toString(cell) + " was returned twice before a reset";
                }
                seen[id] = true;
            }
            sol.reset();
        }
        if (m * n <= 6) {
            int per = 10000;
            int[] first = new int[m * n];
            int[] second = new int[m * n];
            for (int t = 0; t < per * m * n; t++) {
                int[] a = sol.flip();
                first[a[0] * n + a[1]]++;
                if (m * n > 1) {
                    int[] b = sol.flip();
                    second[b[0] * n + b[1]]++;
                }
                sol.reset();
            }
            for (int id = 0; id < m * n; id++) {
                if (first[id] < per * 0.93 || first[id] > per * 1.07) {
                    return "not uniform: a cell was the first flip " + first[id] + " times, expected about " + per;
                }
                if (m * n > 1 && (second[id] < per * 0.93 || second[id] > per * 1.07)) {
                    return "not uniform: a cell was the second flip " + second[id] + " times, expected about " + per;
                }
            }
        }
        return "ok";
    }
}
