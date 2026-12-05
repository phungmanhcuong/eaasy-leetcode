class Solution {
    public long maxScore(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] seen = new boolean[n];
        List<int[]> parts = new ArrayList<>(); // {is a cycle (1/0), size}
        for (int s = 0; s < n; s++) {
            if (seen[s]) {
                continue;
            }
            int size = 0;
            int degreeSum = 0;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(s);
            seen[s] = true;
            while (!stack.isEmpty()) {
                int v = stack.pop();
                size++;
                degreeSum += adj.get(v).size();
                for (int u : adj.get(v)) {
                    if (!seen[u]) {
                        seen[u] = true;
                        stack.push(u);
                    }
                }
            }
            boolean cycle = degreeSum / 2 == size; // as many edges as nodes
            parts.add(new int[] {cycle ? 1 : 0, size});
        }
        parts.sort((a, b) -> a[0] != b[0] ? b[0] - a[0] : b[1] - a[1]); // cycles first, bigger first
        long next = n; // the largest value not handed out yet
        long total = 0;
        for (int[] p : parts) {
            int size = p[1];
            long[] v = new long[size]; // this part's values, largest first
            for (int i = 0; i < size; i++) {
                v[i] = next - i;
            }
            next -= size;
            total += zigzag(v, p[0] == 1);
        }
        return total;
    }

    /** Score of values v (largest first) placed largest-in-the-middle, alternating sides. */
    private long zigzag(long[] v, boolean cycle) {
        int s = v.length;
        if (s < 2) {
            return 0;
        }
        long score = v[0] * v[1]; // the middle and its first neighbour
        if (s >= 3) {
            score += v[0] * v[2]; // its other neighbour
        }
        for (int i = 1; i + 2 < s; i++) {
            score += v[i] * v[i + 2]; // each side continues outward
        }
        if (cycle && s >= 3) {
            score += v[s - 2] * v[s - 1]; // the two smallest close the cycle
        }
        return score;
    }
}
