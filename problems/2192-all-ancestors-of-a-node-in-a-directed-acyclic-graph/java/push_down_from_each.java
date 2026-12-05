class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<List<Integer>> children = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
            res.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            children.get(e[0]).add(e[1]);
        }
        for (int a = 0; a < n; a++) { // in increasing order, so every list comes out sorted
            boolean[] seen = new boolean[n];
            Deque<Integer> stack = new ArrayDeque<>(children.get(a));
            while (!stack.isEmpty()) {
                int v = stack.pop();
                if (seen[v]) {
                    continue;
                }
                seen[v] = true;
                res.get(v).add(a); // a can reach v, so a is an ancestor of v
                stack.addAll(children.get(v));
            }
        }
        return res;
    }
}
