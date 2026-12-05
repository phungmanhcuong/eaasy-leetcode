class Solution {
    private static final int BITS = 18; // values are below 2^18
    private int[][] child;
    private int[] pass; // how many path values go through each trie node
    private int nodes = 1;

    public int[] maxGeneticDifference(int[] parents, int[][] queries) {
        int n = parents.length;
        List<List<Integer>> kids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            kids.add(new ArrayList<>());
        }
        int root = 0;
        for (int i = 0; i < n; i++) {
            if (parents[i] == -1) {
                root = i;
            } else {
                kids.get(parents[i]).add(i);
            }
        }
        List<List<Integer>> asked = new ArrayList<>(); // node -> indexes of its queries
        for (int i = 0; i < n; i++) {
            asked.add(new ArrayList<>());
        }
        for (int q = 0; q < queries.length; q++) {
            asked.get(queries[q][0]).add(q);
        }
        child = new int[n * BITS + 1][2];
        pass = new int[n * BITS + 1];
        int[] res = new int[queries.length];
        int[] nextKid = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // the DFS path, without recursion
        stack.push(root);
        update(root, 1);
        for (int q : asked.get(root)) {
            res[q] = best(queries[q][1]);
        }
        while (!stack.isEmpty()) {
            int v = stack.peek();
            if (nextKid[v] < kids.get(v).size()) {
                int u = kids.get(v).get(nextKid[v]++);
                update(u, 1); // u joins the path
                for (int q : asked.get(u)) {
                    res[q] = best(queries[q][1]);
                }
                stack.push(u);
            } else {
                update(stack.pop(), -1); // leaving v: it is no longer on the path
            }
        }
        return res;
    }

    private void update(int value, int delta) {
        int node = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int bit = value >> b & 1;
            if (child[node][bit] == 0) {
                child[node][bit] = nodes++;
            }
            node = child[node][bit];
            pass[node] += delta;
        }
    }

    private int best(int x) { // the largest x ^ value over the values on the path
        int node = 0;
        int res = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int want = (x >> b & 1) ^ 1;
            int next = child[node][want];
            if (next != 0 && pass[next] > 0) {
                res |= 1 << b;
                node = next;
            } else {
                node = child[node][want ^ 1];
            }
        }
        return res;
    }
}
