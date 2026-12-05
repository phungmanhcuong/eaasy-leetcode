class Solution {
    private int[] parent;

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int provinces = n; // every city alone at first
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // the matrix is symmetric: the upper triangle is enough
                if (isConnected[i][j] == 1) {
                    int a = find(i);
                    int b = find(j);
                    if (a != b) {
                        parent[a] = b;
                        provinces--; // two groups became one
                    }
                }
            }
        }
        return provinces;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving
            x = parent[x];
        }
        return x;
    }
}
