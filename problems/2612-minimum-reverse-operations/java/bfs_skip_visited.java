class Solution {
    private int[] next; // next[i]: a candidate for the first unvisited position >= i with i's parity

    public int[] minReverseOperations(int n, int p, int[] banned, int k) {
        next = new int[n + 2];
        for (int i = 0; i < n + 2; i++) {
            next[i] = i;
        }
        int[] res = new int[n];
        Arrays.fill(res, -1);
        for (int b : banned) {
            next[b] = b + 2; // never reachable
        }
        next[p] = p + 2;
        res[p] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(p);
        while (!queue.isEmpty()) {
            int i = queue.poll();
            int lo = Math.max(0, i - k + 1); // the leftmost window start that contains i
            int hi = Math.min(i, n - k); // the rightmost one
            int from = 2 * lo + k - 1 - i; // where i lands for each window, in steps of 2
            int to = 2 * hi + k - 1 - i;
            for (int j = find(from); j <= to; j = find(j + 2)) {
                res[j] = res[i] + 1;
                next[j] = j + 2; // visited: skip it from now on
                queue.add(j);
            }
        }
        return res;
    }

    private int find(int x) {
        if (x >= next.length) {
            return x;
        }
        int root = x;
        while (root < next.length && next[root] != root) {
            root = next[root];
        }
        while (x < next.length && next[x] != x) { // shorten the path for later searches
            int t = next[x];
            next[x] = root;
            x = t;
        }
        return root;
    }
}
