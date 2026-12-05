class Solution {
    public int findLongestChain(int[][] pairs) {
        int[][] sorted = pairs.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int n = sorted.length;
        int[] best = new int[n]; // best[i]: longest chain whose last pair is i
        int res = 0;
        for (int i = 0; i < n; i++) {
            best[i] = 1;
            for (int j = 0; j < i; j++) {
                if (sorted[j][1] < sorted[i][0]) {
                    best[i] = Math.max(best[i], best[j] + 1);
                }
            }
            res = Math.max(res, best[i]);
        }
        return res;
    }
}
