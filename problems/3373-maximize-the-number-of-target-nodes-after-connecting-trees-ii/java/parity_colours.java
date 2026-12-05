class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        int[] colour1 = colours(edges1);
        int[] colour2 = colours(edges2);
        int[] count1 = new int[2];
        for (int c : colour1) {
            count1[c]++;
        }
        int[] count2 = new int[2];
        for (int c : colour2) {
            count2[c]++;
        }
        int best2 = Math.max(count2[0], count2[1]); // pick the side of tree 2 that ends up at even distance
        int[] res = new int[colour1.length];
        for (int i = 0; i < colour1.length; i++) {
            res[i] = count1[colour1[i]] + best2; // same colour = even distance in tree 1
        }
        return res;
    }

    /** Two-colouring of a tree: neighbours get different colours. */
    private int[] colours(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] colour = new int[n];
        Arrays.fill(colour, -1);
        colour[0] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int u : adj.get(v)) {
                if (colour[u] == -1) {
                    colour[u] = 1 - colour[v];
                    queue.add(u);
                }
            }
        }
        return colour;
    }
}
