class Solution {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int[] degree = new int[n + 1];
        Map<Long, Integer> shared = new HashMap<>(); // edges between the same two nodes
        for (int[] e : edges) {
            int a = Math.min(e[0], e[1]);
            int b = Math.max(e[0], e[1]);
            degree[a]++;
            degree[b]++;
            shared.merge((long) a * (n + 1) + b, 1, Integer::sum);
        }
        int[] sorted = Arrays.copyOfRange(degree, 1, n + 1);
        Arrays.sort(sorted);
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int limit = queries[q];
            int count = 0;
            int lo = 0;
            int hi = n - 1;
            while (lo < hi) { // pairs with deg(a) + deg(b) > limit
                if (sorted[lo] + sorted[hi] > limit) {
                    count += hi - lo; // sorted[hi] works with every value from lo to hi - 1
                    hi--;
                } else {
                    lo++;
                }
            }
            for (Map.Entry<Long, Integer> e : shared.entrySet()) {
                int a = (int) (e.getKey() / (n + 1));
                int b = (int) (e.getKey() % (n + 1));
                int sum = degree[a] + degree[b];
                if (sum > limit && sum - e.getValue() <= limit) {
                    count--; // the shared edges were counted twice: the real count is too small
                }
            }
            res[q] = count;
        }
        return res;
    }
}
