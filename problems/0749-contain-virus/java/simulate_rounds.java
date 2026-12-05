class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int containVirus(int[][] isInfected) {
        int m = isInfected.length;
        int n = isInfected[0].length;
        int[][] grid = new int[m][];
        for (int r = 0; r < m; r++) {
            grid[r] = isInfected[r].clone(); // 0 healthy, 1 infected and active, -1 infected and walled off
        }
        int walls = 0;
        while (true) {
            boolean[][] seen = new boolean[m][n];
            List<List<int[]>> regions = new ArrayList<>(); // cells of each active region
            List<Set<Integer>> frontiers = new ArrayList<>(); // healthy cells each region would infect
            List<Integer> needed = new ArrayList<>(); // walls needed around each region
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] != 1 || seen[r][c]) {
                        continue;
                    }
                    List<int[]> cells = new ArrayList<>();
                    Set<Integer> frontier = new HashSet<>();
                    int count = 0;
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[] {r, c});
                    seen[r][c] = true;
                    while (!stack.isEmpty()) {
                        int[] cur = stack.pop();
                        cells.add(cur);
                        for (int[] d : DIRS) {
                            int nr = cur[0] + d[0];
                            int nc = cur[1] + d[1];
                            if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                                continue;
                            }
                            if (grid[nr][nc] == 0) {
                                frontier.add(nr * n + nc); // a threatened cell is counted once ...
                                count++; // ... but every shared side needs its own wall
                            } else if (grid[nr][nc] == 1 && !seen[nr][nc]) {
                                seen[nr][nc] = true;
                                stack.push(new int[] {nr, nc});
                            }
                        }
                    }
                    regions.add(cells);
                    frontiers.add(frontier);
                    needed.add(count);
                }
            }
            int worst = -1;
            for (int i = 0; i < regions.size(); i++) {
                if (worst < 0 || frontiers.get(i).size() > frontiers.get(worst).size()) {
                    worst = i;
                }
            }
            if (worst < 0 || frontiers.get(worst).isEmpty()) {
                return walls; // no active region can spread any more
            }
            walls += needed.get(worst);
            for (int[] cell : regions.get(worst)) {
                grid[cell[0]][cell[1]] = -1; // quarantined for good
            }
            for (int i = 0; i < regions.size(); i++) {
                if (i != worst) {
                    for (int code : frontiers.get(i)) {
                        grid[code / n][code % n] = 1; // the other regions spread overnight
                    }
                }
            }
        }
    }
}
