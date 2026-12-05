class Solution {
    public int[] colorTheArray(int n, int[][] queries) {
        int[] color = new int[n + 2]; // padded with 0 at both ends (0 = no colour)
        int pairs = 0;
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int i = queries[q][0] + 1;
            int c = queries[q][1];
            pairs -= same(color, i, i - 1) + same(color, i, i + 1); // forget this cell's old pairs
            color[i] = c;
            pairs += same(color, i, i - 1) + same(color, i, i + 1); // count its new pairs
            res[q] = pairs;
        }
        return res;
    }

    private int same(int[] color, int a, int b) {
        return color[a] != 0 && color[a] == color[b] ? 1 : 0;
    }
}
