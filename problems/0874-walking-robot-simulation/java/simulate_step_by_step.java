class Solution {
    public int robotSim(int[] commands, int[][] obstacles) {
        Set<Long> blocked = new HashSet<>();
        for (int[] o : obstacles) {
            blocked.add(key(o[0], o[1]));
        }
        int[] dx = {0, 1, 0, -1}; // north, east, south, west: +1 turns right, +3 turns left
        int[] dy = {1, 0, -1, 0};
        int x = 0;
        int y = 0;
        int dir = 0;
        int best = 0;
        for (int cmd : commands) {
            if (cmd == -1) {
                dir = (dir + 1) % 4;
            } else if (cmd == -2) {
                dir = (dir + 3) % 4;
            } else {
                for (int step = 0; step < cmd; step++) {
                    int nx = x + dx[dir];
                    int ny = y + dy[dir];
                    if (blocked.contains(key(nx, ny))) {
                        break; // stay in front of the obstacle; later commands still apply
                    }
                    x = nx;
                    y = ny;
                }
                best = Math.max(best, x * x + y * y);
            }
        }
        return best;
    }

    private long key(int x, int y) {
        return (long) (x + 30000) * 60001 + (y + 30000); // one number per cell: coordinates are within +-30000
    }
}
