class Solution {
    private static final int[][] ROOK = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final int[][] BISHOP = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    private List<List<int[]>> moves; // per piece: {dr, dc, steps}
    private int[][] start;
    private int[][] chosen;
    private int count;

    public int countCombinations(String[] pieces, int[][] positions) {
        int n = pieces.length;
        start = positions;
        moves = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<int[]> list = new ArrayList<>();
            list.add(new int[] {0, 0, 0}); // staying put
            List<int[]> dirs = new ArrayList<>();
            if (!pieces[i].equals("bishop")) {
                dirs.addAll(Arrays.asList(ROOK));
            }
            if (!pieces[i].equals("rook")) {
                dirs.addAll(Arrays.asList(BISHOP));
            }
            for (int[] d : dirs) {
                for (int s = 1; ; s++) {
                    int r = positions[i][0] + d[0] * s;
                    int c = positions[i][1] + d[1] * s;
                    if (r < 1 || r > 8 || c < 1 || c > 8) {
                        break;
                    }
                    list.add(new int[] {d[0], d[1], s});
                }
            }
            moves.add(list);
        }
        chosen = new int[n][];
        count = 0;
        choose(0);
        return count;
    }

    private void choose(int i) {
        if (i == chosen.length) {
            if (valid()) {
                count++;
            }
            return;
        }
        for (int[] m : moves.get(i)) {
            chosen[i] = m;
            choose(i + 1);
        }
    }

    /** Simulate second by second: no two pieces may share a square at the same time. */
    private boolean valid() {
        for (int t = 1; t <= 7; t++) {
            for (int a = 0; a < chosen.length; a++) {
                for (int b = a + 1; b < chosen.length; b++) {
                    int ta = Math.min(t, chosen[a][2]); // a piece stops once it reaches its target
                    int tb = Math.min(t, chosen[b][2]);
                    if (start[a][0] + chosen[a][0] * ta == start[b][0] + chosen[b][0] * tb
                            && start[a][1] + chosen[a][1] * ta == start[b][1] + chosen[b][1] * tb) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
