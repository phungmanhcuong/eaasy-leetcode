class Solution {
    public int countRoutes(int[] locations, int start, int finish, int fuel) {
        final int mod = 1_000_000_007;
        int n = locations.length;
        int[][] ways = new int[fuel + 1][n]; // ways[f][c]: routes from city c to finish with at most f fuel
        for (int f = 0; f <= fuel; f++) {
            for (int c = 0; c < n; c++) {
                long count = c == finish ? 1 : 0; // stopping here is one route
                for (int next = 0; next < n; next++) {
                    int cost = Math.abs(locations[c] - locations[next]);
                    if (next != c && cost <= f) {
                        count += ways[f - cost][next]; // drive to `next`, then continue from there
                    }
                }
                ways[f][c] = (int) (count % mod);
            }
        }
        return ways[fuel][start];
    }
}
