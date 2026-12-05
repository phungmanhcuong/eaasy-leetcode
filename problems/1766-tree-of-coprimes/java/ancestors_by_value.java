class Solution {
    public int[] getCoprimes(int[] nums, int[][] edges) {
        int n = nums.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[][] coprime = new boolean[51][51];
        for (int a = 1; a <= 50; a++) {
            for (int b = 1; b <= 50; b++) {
                coprime[a][b] = gcd(a, b) == 1;
            }
        }
        List<Deque<int[]>> byValue = new ArrayList<>(); // value -> ancestors with it, {node, depth}, deepest on top
        for (int v = 0; v <= 50; v++) {
            byValue.add(new ArrayDeque<>());
        }
        int[] res = new int[n];
        int[] depth = new int[n];
        int[] parent = new int[n];
        int[] nextChild = new int[n]; // how far each node's adjacency list has been walked
        Arrays.fill(parent, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // the DFS path, without recursion
        stack.push(0);
        res[0] = -1;
        byValue.get(nums[0]).push(new int[] {0, 0});
        while (!stack.isEmpty()) {
            int v = stack.peek();
            if (nextChild[v] < adj.get(v).size()) {
                int u = adj.get(v).get(nextChild[v]++);
                if (u == parent[v]) {
                    continue;
                }
                parent[u] = v;
                depth[u] = depth[v] + 1;
                int best = -1;
                int bestDepth = -1;
                for (int val = 1; val <= 50; val++) { // the deepest ancestor whose value is coprime with u's
                    Deque<int[]> s = byValue.get(val);
                    if (coprime[val][nums[u]] && !s.isEmpty() && s.peek()[1] > bestDepth) {
                        best = s.peek()[0];
                        bestDepth = s.peek()[1];
                    }
                }
                res[u] = best;
                byValue.get(nums[u]).push(new int[] {u, depth[u]}); // u is now on the path
                stack.push(u);
            } else {
                stack.pop(); // leaving v: it is no longer an ancestor
                byValue.get(nums[v]).pop();
            }
        }
        return res;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
