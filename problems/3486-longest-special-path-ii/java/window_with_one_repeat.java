class Solution {
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = nums.length;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[] {e[1], e[2]});
            adj.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int maxV = 0;
        for (int x : nums) {
            maxV = Math.max(maxV, x);
        }
        int[] last = new int[maxV + 1]; // last path position of each value (-1 = not on the path)
        Arrays.fill(last, -1);
        long[] dist = new long[n]; // dist[d]: distance from the root to the path node at depth d
        long bestLen = -1;
        int bestNodes = 0;
        // frames: {node, parent, depth, window start, repeat position, distance}; node < 0 means "leave"
        Deque<long[]> stack = new ArrayDeque<>();
        stack.push(new long[] {0, -1, 0, 0, -1, 0});
        while (!stack.isEmpty()) {
            long[] f = stack.pop();
            if (f[0] < 0) { // leaving: restore the value's previous position
                last[nums[(int) ~f[0]]] = (int) f[1];
                continue;
            }
            int v = (int) f[0];
            int d = (int) f[2];
            int start = (int) f[3];
            int rep = (int) f[4]; // earlier copy of the one repeated value (-1 or < start: none)
            dist[d] = f[5];
            int p = last[nums[v]];
            if (p >= start) { // this value is already in the window
                if (rep < start) {
                    rep = p; // the one allowed repeat
                } else {
                    start = Math.min(p, rep) + 1; // two repeats: cut past the earlier one
                    rep = Math.max(p, rep);
                }
            }
            long len = dist[d] - dist[start];
            int nodes = d - shortestStart(dist, start, d) + 1; // skip zero-length edges at the top
            if (len > bestLen || (len == bestLen && nodes < bestNodes)) {
                bestLen = len;
                bestNodes = nodes;
            }
            stack.push(new long[] {~v, p, 0, 0, 0, 0});
            last[nums[v]] = d;
            for (int[] e : adj.get(v)) {
                if (e[0] != f[1]) {
                    stack.push(new long[] {e[0], v, d + 1, start, rep, f[5] + e[1]});
                }
            }
        }
        return new int[] {(int) bestLen, bestNodes};
    }

    /** The last depth in [start, d] whose distance equals dist[start]. */
    private int shortestStart(long[] dist, int start, int d) {
        int lo = start;
        int hi = d;
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (dist[mid] == dist[start]) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }
}
