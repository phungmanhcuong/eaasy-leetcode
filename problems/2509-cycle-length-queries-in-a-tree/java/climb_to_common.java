class Solution {
    public int[] cycleLengthQueries(int n, int[][] queries) {
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int a = queries[q][0];
            int b = queries[q][1];
            int steps = 0;
            while (a != b) {
                if (a > b) {
                    a /= 2; // the bigger number is the deeper node (or the same depth): move it up
                } else {
                    b /= 2;
                }
                steps++;
            }
            res[q] = steps + 1; // the path between them plus the new edge
        }
        return res;
    }
}
