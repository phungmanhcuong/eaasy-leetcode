class Solution {
    private final List<int[]> extra = new ArrayList<>(); // one entry per stone that must move
    private final List<int[]> empty = new ArrayList<>(); // cells with no stone

    public int minimumMoves(int[][] grid) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (grid[r][c] == 0) {
                    empty.add(new int[] {r, c});
                }
                for (int k = 1; k < grid[r][c]; k++) {
                    extra.add(new int[] {r, c});
                }
            }
        }
        return match(0, new boolean[empty.size()]);
    }

    /** Cheapest way to send extra stones i, i+1, ... to the empty cells not used yet. */
    private int match(int i, boolean[] used) {
        if (i == extra.size()) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int j = 0; j < empty.size(); j++) {
            if (!used[j]) {
                used[j] = true;
                int dist = Math.abs(extra.get(i)[0] - empty.get(j)[0]) + Math.abs(extra.get(i)[1] - empty.get(j)[1]);
                best = Math.min(best, dist + match(i + 1, used));
                used[j] = false;
            }
        }
        return best;
    }
}
