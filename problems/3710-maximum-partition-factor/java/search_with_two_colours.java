class Solution {
    private int[][] pts;

    public int maxPartitionFactor(int[][] points) {
        pts = points;
        int n = points.length;
        if (n == 2) {
            return 0; // each group has one point: no pairs inside
        }
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                set.add(dist(i, j));
            }
        }
        Integer[] cand = set.toArray(new Integer[0]); // the answer is one of these distances
        int lo = 0;
        int hi = cand.length - 1;
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (twoColourable(cand[mid])) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return cand[lo];
    }

    private int dist(int i, int j) {
        return Math.abs(pts[i][0] - pts[j][0]) + Math.abs(pts[i][1] - pts[j][1]);
    }

    /** Can pairs closer than d always be split into different groups? */
    private boolean twoColourable(int d) {
        int n = pts.length;
        int[] colour = new int[n];
        Arrays.fill(colour, -1);
        for (int s = 0; s < n; s++) {
            if (colour[s] != -1) {
                continue;
            }
            colour[s] = 0;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v = 0; v < n; v++) {
                    if (v == u || dist(u, v) >= d) {
                        continue; // far enough apart: no rule
                    }
                    if (colour[v] == -1) {
                        colour[v] = 1 - colour[u];
                        queue.add(v);
                    } else if (colour[v] == colour[u]) {
                        return false; // two close points forced into one group
                    }
                }
            }
        }
        return true;
    }
}
