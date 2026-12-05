class Solution {
    private static final long MOD = 1_000_000_007;

    public int sumOfPowers(int[] nums, int k) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);
        TreeSet<Integer> gaps = new TreeSet<>(); // every possible "smallest gap"
        gaps.add(0);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                gaps.add(a[j] - a[i]);
            }
        }
        long answer = 0;
        int prev = 0;
        for (int d : gaps) {
            if (d > 0) {
                // every k-subsequence with all gaps >= d adds (d - prev) to the sum
                answer = (answer + (long) (d - prev) % MOD * countAtLeast(a, k, d)) % MOD;
            }
            prev = d;
        }
        return (int) answer;
    }

    /** Number of k-subsequences of sorted a whose neighbouring gaps are all at least d. */
    private long countAtLeast(int[] a, int k, int d) {
        int n = a.length;
        long[][] ways = new long[n][k + 1]; // ways[i][j]: j chosen numbers, the last one a[i]
        long[][] pre = new long[n + 1][k + 1]; // prefix sums of ways over i
        int p = 0; // a[0..p-1] are at least d below a[i]
        for (int i = 0; i < n; i++) {
            while (p < i && a[i] - a[p] >= d) {
                p++;
            }
            ways[i][1] = 1;
            for (int j = 2; j <= k; j++) {
                ways[i][j] = pre[p][j - 1]; // the previous number is any a[q] with q < p
            }
            for (int j = 1; j <= k; j++) {
                pre[i + 1][j] = (pre[i][j] + ways[i][j]) % MOD;
            }
        }
        return pre[n][k];
    }
}
