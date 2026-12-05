class Solution {
    public int numSquarefulPerms(int[] nums) {
        int n = nums.length;
        boolean[][] ok = new boolean[n][n]; // may nums[i] and nums[j] be neighbours
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                long s = (long) nums[i] + nums[j];
                long r = Math.round(Math.sqrt((double) s));
                ok[i][j] = i != j && r * r == s;
            }
        }
        long[][] paths = new long[1 << n][n]; // paths[mask][last]: orderings of the indices in mask ending at last
        for (int i = 0; i < n; i++) {
            paths[1 << i][i] = 1;
        }
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int last = 0; last < n; last++) {
                if (paths[mask][last] == 0) {
                    continue;
                }
                for (int next = 0; next < n; next++) {
                    if ((mask >> next & 1) == 0 && ok[last][next]) {
                        paths[mask | 1 << next][next] += paths[mask][last];
                    }
                }
            }
        }
        long total = 0;
        for (int last = 0; last < n; last++) {
            total += paths[(1 << n) - 1][last];
        }
        // index orderings that differ only by swapping equal values are the same array
        Map<Integer, Integer> multiplicity = new HashMap<>();
        for (int x : nums) {
            multiplicity.merge(x, 1, Integer::sum);
        }
        for (int m : multiplicity.values()) {
            for (int f = 2; f <= m; f++) {
                total /= f;
            }
        }
        return (int) total;
    }
}
