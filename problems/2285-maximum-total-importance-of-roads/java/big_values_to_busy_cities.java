class Solution {
    public long maximumImportance(int n, int[][] roads) {
        long[] degree = new long[n];
        for (int[] r : roads) {
            degree[r[0]]++;
            degree[r[1]]++;
        }
        Arrays.sort(degree); // the busiest cities get the largest values
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += degree[i] * (i + 1); // each value counts once per road
        }
        return total;
    }
}
