class Solution {
    public List<Integer> maxPrimeSubset(int n, int s) {
        List<Integer> primes = new ArrayList<>();
        for (int p = 2; p <= n; p++) {
            boolean prime = true;
            for (int d = 2; d * d <= p && prime; d++) {
                prime = p % d != 0;
            }
            if (prime) {
                primes.add(p);
            }
        }
        int m = primes.size();
        final int inf = Integer.MAX_VALUE / 2;
        int[][] fewest = new int[m + 1][s + 1]; // using primes i .. m - 1, exact sum t
        for (int[] row : fewest) {
            Arrays.fill(row, inf);
        }
        fewest[m][0] = 0;
        for (int i = m - 1; i >= 0; i--) {
            int p = primes.get(i);
            for (int t = 0; t <= s; t++) {
                fewest[i][t] = fewest[i + 1][t]; // skip p
                if (t >= p && fewest[i + 1][t - p] + 1 < fewest[i][t]) {
                    fewest[i][t] = fewest[i + 1][t - p] + 1; // take p
                }
            }
        }
        int target = 0;
        for (int t = s; t >= 1; t--) {
            if (fewest[0][t] < inf) {
                target = t; // the largest sum we can make
                break;
            }
        }
        List<Integer> res = new ArrayList<>();
        int left = target;
        for (int i = 0; i < m && left > 0; i++) {
            int p = primes.get(i);
            if (p <= left && fewest[i + 1][left - p] == fewest[i][left] - 1) {
                res.add(p); // taking the smaller prime keeps the list smallest
                left -= p;
            }
        }
        return res;
    }
}
