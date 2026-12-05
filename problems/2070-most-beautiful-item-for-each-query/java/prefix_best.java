class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        int n = items.length;
        int[][] it = items.clone();
        Arrays.sort(it, (a, b) -> a[0] - b[0]); // by price
        int[] best = new int[n]; // best beauty among the i + 1 cheapest items
        for (int i = 0; i < n; i++) {
            best[i] = Math.max(i > 0 ? best[i - 1] : 0, it[i][1]);
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0;
            int hi = n;
            while (lo < hi) { // how many items cost at most the query
                int mid = (lo + hi) / 2;
                if (it[mid][0] <= queries[q]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[q] = lo == 0 ? 0 : best[lo - 1];
        }
        return res;
    }
}
