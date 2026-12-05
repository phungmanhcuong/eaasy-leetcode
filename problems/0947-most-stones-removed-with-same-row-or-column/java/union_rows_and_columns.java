class Solution {
    private final Map<Integer, Integer> parent = new HashMap<>();

    public int removeStones(int[][] stones) {
        for (int[] s : stones) {
            // rows are the nodes 0..10000, columns the nodes 10001..20001: a stone joins its row and column
            int a = find(s[0]);
            int b = find(s[1] + 10001);
            if (a != b) {
                parent.put(a, b);
            }
        }
        Set<Integer> roots = new HashSet<>();
        for (int[] s : stones) {
            roots.add(find(s[0]));
        }
        return stones.length - roots.size(); // each component can be reduced to one stone
    }

    private int find(int x) {
        parent.putIfAbsent(x, x);
        int root = x;
        while (parent.get(root) != root) {
            root = parent.get(root);
        }
        while (parent.get(x) != root) { // path compression
            int next = parent.get(x);
            parent.put(x, root);
            x = next;
        }
        return root;
    }
}
