class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
        boolean[][] isQueen = new boolean[8][8];
        for (int[] q : queens) {
            isQueen[q[0]][q[1]] = true;
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }
                int r = king[0] + dr;
                int c = king[1] + dc;
                while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                    if (isQueen[r][c]) {
                        res.add(Arrays.asList(r, c)); // the nearest queen on this ray; those behind are blocked
                        break;
                    }
                    r += dr;
                    c += dc;
                }
            }
        }
        return res;
    }
}
