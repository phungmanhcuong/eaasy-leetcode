class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        int[][] byTime = logs.clone();
        Arrays.sort(byTime, (a, b) -> Integer.compare(a[1], b[1]));
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));
        int[] count = new int[n + 1]; // requests per server inside the window
        int busy = 0; // servers with at least one request inside the window
        int lo = 0;
        int hi = 0;
        int[] res = new int[queries.length];
        for (int qi : order) {
            int q = queries[qi];
            while (hi < byTime.length && byTime[hi][1] <= q) { // requests that entered the window
                if (count[byTime[hi][0]]++ == 0) {
                    busy++;
                }
                hi++;
            }
            while (lo < hi && byTime[lo][1] < q - x) { // requests that left the window
                if (--count[byTime[lo][0]] == 0) {
                    busy--;
                }
                lo++;
            }
            res[qi] = n - busy;
        }
        return res;
    }
}
