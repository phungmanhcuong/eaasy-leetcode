class Solution {
    private int[] parent;

    public int[] processQueries(int c, int[][] connections, int[][] queries) {
        parent = new int[c + 1];
        for (int i = 0; i <= c; i++) {
            parent[i] = i;
        }
        for (int[] e : connections) {
            parent[find(e[0])] = find(e[1]);
        }
        Map<Integer, PriorityQueue<Integer>> grid = new HashMap<>(); // root -> station ids, smallest first
        for (int s = 1; s <= c; s++) {
            grid.computeIfAbsent(find(s), z -> new PriorityQueue<>()).add(s);
        }
        boolean[] offline = new boolean[c + 1];
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            int x = q[1];
            if (q[0] == 2) {
                offline[x] = true; // the heap is cleaned up lazily
                continue;
            }
            if (!offline[x]) {
                res.add(x); // it handles the check itself
                continue;
            }
            PriorityQueue<Integer> heap = grid.get(find(x));
            while (!heap.isEmpty() && offline[heap.peek()]) {
                heap.poll(); // offline for good: drop it
            }
            res.add(heap.isEmpty() ? -1 : heap.peek());
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private int find(int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
