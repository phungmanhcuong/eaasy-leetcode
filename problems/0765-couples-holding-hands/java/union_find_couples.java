class Solution {
    private int[] parent;

    public int minSwapsCouples(int[] row) {
        int couples = row.length / 2;
        parent = new int[couples];
        for (int i = 0; i < couples; i++) {
            parent[i] = i;
        }
        int components = couples;
        for (int i = 0; i < row.length; i += 2) {
            int a = find(row[i] / 2); // the couples of the two people sharing this sofa
            int b = find(row[i + 1] / 2);
            if (a != b) {
                parent[a] = b;
                components--;
            }
        }
        return couples - components; // a group of k entangled couples needs k - 1 swaps
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
