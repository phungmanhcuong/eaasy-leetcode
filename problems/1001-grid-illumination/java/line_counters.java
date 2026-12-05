class Solution {
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {
        Map<Integer, Integer> rows = new HashMap<>();
        Map<Integer, Integer> cols = new HashMap<>();
        Map<Integer, Integer> diagonals = new HashMap<>(); // r - c is constant
        Map<Integer, Integer> antiDiagonals = new HashMap<>(); // r + c is constant
        Set<Long> on = new HashSet<>();
        for (int[] lamp : lamps) {
            if (on.add((long) lamp[0] * n + lamp[1])) { // the same lamp may be listed twice
                rows.merge(lamp[0], 1, Integer::sum);
                cols.merge(lamp[1], 1, Integer::sum);
                diagonals.merge(lamp[0] - lamp[1], 1, Integer::sum);
                antiDiagonals.merge(lamp[0] + lamp[1], 1, Integer::sum);
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int r = queries[q][0];
            int c = queries[q][1];
            boolean lit = rows.getOrDefault(r, 0) > 0 || cols.getOrDefault(c, 0) > 0
                || diagonals.getOrDefault(r - c, 0) > 0 || antiDiagonals.getOrDefault(r + c, 0) > 0;
            res[q] = lit ? 1 : 0;
            for (int nr = r - 1; nr <= r + 1; nr++) { // switch off the lamps in the 3 x 3 block
                for (int nc = c - 1; nc <= c + 1; nc++) {
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && on.remove((long) nr * n + nc)) {
                        rows.merge(nr, -1, Integer::sum);
                        cols.merge(nc, -1, Integer::sum);
                        diagonals.merge(nr - nc, -1, Integer::sum);
                        antiDiagonals.merge(nr + nc, -1, Integer::sum);
                    }
                }
            }
        }
        return res;
    }
}
