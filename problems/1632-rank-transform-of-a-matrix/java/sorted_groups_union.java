class Solution {
    private int[] parent;

    public int[][] matrixRankTransform(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        TreeMap<Integer, List<int[]>> byValue = new TreeMap<>(); // value -> its cells, smallest value first
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                byValue.computeIfAbsent(matrix[r][c], v -> new ArrayList<>()).add(new int[] {r, c});
            }
        }
        int[] rowTop = new int[m]; // highest rank given so far in each row
        int[] colTop = new int[n]; // ... and in each column
        int[][] rank = new int[m][n];
        parent = new int[m + n]; // ids 0..m-1 are rows, m..m+n-1 are columns
        for (List<int[]> cells : byValue.values()) {
            for (int[] cell : cells) { // fresh groups for this value
                parent[cell[0]] = cell[0];
                parent[m + cell[1]] = m + cell[1];
            }
            for (int[] cell : cells) { // a cell joins its row and its column: equal values there share a rank
                union(cell[0], m + cell[1]);
            }
            Map<Integer, Integer> groupRank = new HashMap<>();
            for (int[] cell : cells) {
                int g = find(cell[0]);
                int need = Math.max(rowTop[cell[0]], colTop[cell[1]]) + 1; // above everything smaller in line
                groupRank.merge(g, need, Math::max);
            }
            for (int[] cell : cells) {
                int v = groupRank.get(find(cell[0]));
                rank[cell[0]][cell[1]] = v;
                rowTop[cell[0]] = v;
                colTop[cell[1]] = v;
            }
        }
        return rank;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
