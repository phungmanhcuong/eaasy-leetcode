class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] seen = new boolean[n];
        int provinces = 0;
        for (int city = 0; city < n; city++) {
            if (!seen[city]) {
                provinces++; // a city not reached from any earlier one starts a new province
                visit(isConnected, city, seen);
            }
        }
        return provinces;
    }

    private void visit(int[][] g, int city, boolean[] seen) {
        seen[city] = true;
        for (int other = 0; other < g.length; other++) {
            if (g[city][other] == 1 && !seen[other]) {
                visit(g, other, seen);
            }
        }
    }
}
