class Solution {
    public int mostFrequentPrime(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] dirs = {{0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};
        Map<Integer, Integer> count = new HashMap<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                for (int[] d : dirs) {
                    int v = mat[r][c];
                    int i = r + d[0];
                    int j = c + d[1];
                    while (i >= 0 && j >= 0 && i < m && j < n) {
                        v = v * 10 + mat[i][j]; // add the next digit
                        if (isPrime(v)) {
                            count.merge(v, 1, Integer::sum); // only numbers above 10 get here
                        }
                        i += d[0];
                        j += d[1];
                    }
                }
            }
        }
        int best = -1;
        int bestCount = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int v = e.getKey();
            int f = e.getValue();
            if (f > bestCount || (f == bestCount && v > best)) {
                best = v;
                bestCount = f;
            }
        }
        return best;
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int d = 2; (long) d * d <= x; d++) {
            if (x % d == 0) {
                return false;
            }
        }
        return true;
    }
}
