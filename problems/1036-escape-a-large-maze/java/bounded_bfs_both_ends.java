class Solution {
    private static final int SIZE = 1_000_000;

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        Set<Long> walls = new HashSet<>();
        for (int[] b : blocked) {
            walls.add(key(b[0], b[1]));
        }
        // B blockers (with the grid edges) can enclose at most B * (B - 1) / 2 cells
        int limit = blocked.length * (blocked.length - 1) / 2;
        return notTrapped(walls, source, target, limit) && notTrapped(walls, target, source, limit);
    }

    /** True if the search from `from` reaches `to` or visits more cells than any enclosure can hold. */
    private boolean notTrapped(Set<Long> walls, int[] from, int[] to, int limit) {
        Set<Long> seen = new HashSet<>();
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(from);
        seen.add(key(from[0], from[1]));
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            if (seen.size() > limit) {
                return true; // too many cells for a closed region: this side is in the open
            }
            int[] cell = queue.poll();
            if (cell[0] == to[0] && cell[1] == to[1]) {
                return true;
            }
            for (int[] d : dirs) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];
                if (nr < 0 || nr >= SIZE || nc < 0 || nc >= SIZE) {
                    continue;
                }
                long k = key(nr, nc);
                if (!walls.contains(k) && seen.add(k)) {
                    queue.add(new int[] {nr, nc});
                }
            }
        }
        return false; // the reachable region is exhausted without finding the other point
    }

    private long key(int r, int c) {
        return (long) r * SIZE + c;
    }
}
