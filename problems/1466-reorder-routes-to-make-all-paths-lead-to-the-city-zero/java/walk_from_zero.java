class Solution {
    public int minReorder(int n, int[][] connections) {
        List<List<int[]>> adj = new ArrayList<>(); // city -> {neighbour, 1 if the road points to the neighbour}
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] c : connections) {
            adj.get(c[0]).add(new int[] {c[1], 1}); // road c[0] -> c[1]
            adj.get(c[1]).add(new int[] {c[0], 0}); // the same road seen from the other end
        }
        boolean[] seen = new boolean[n];
        seen[0] = true;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        int changes = 0;
        while (!stack.isEmpty()) {
            int v = stack.pop();
            for (int[] e : adj.get(v)) {
                if (!seen[e[0]]) {
                    seen[e[0]] = true;
                    changes += e[1]; // the road points away from city 0: it must be turned around
                    stack.push(e[0]);
                }
            }
        }
        return changes;
    }
}
