class Solution {
    public int longestPath(int[] parent, String s) {
        int n = parent.length;
        int[] childCount = new int[n];
        for (int i = 1; i < n; i++) {
            childCount[parent[i]]++;
        }
        int[] chain = new int[n]; // longest downward chain starting at each node (in nodes)
        int[] top1 = new int[n]; // the two longest chains among its valid children
        int[] top2 = new int[n];
        Deque<Integer> ready = new ArrayDeque<>(); // nodes whose children are all done
        for (int i = 0; i < n; i++) {
            if (childCount[i] == 0) {
                ready.add(i);
            }
        }
        int best = 1;
        while (!ready.isEmpty()) {
            int v = ready.poll();
            chain[v] = 1 + top1[v];
            best = Math.max(best, 1 + top1[v] + top2[v]); // the path bends at v
            int p = parent[v];
            if (p < 0) {
                continue;
            }
            if (s.charAt(p) != s.charAt(v)) { // only chains with a different letter can continue
                if (chain[v] > top1[p]) {
                    top2[p] = top1[p];
                    top1[p] = chain[v];
                } else if (chain[v] > top2[p]) {
                    top2[p] = chain[v];
                }
            }
            if (--childCount[p] == 0) {
                ready.add(p);
            }
        }
        return best;
    }
}
