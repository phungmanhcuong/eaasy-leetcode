class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone();
        int groups = m;
        for (int i = 0; i < n; i++) {
            if (g[i] == -1) {
                g[i] = groups++; // an ungrouped item forms a group of its own
            }
        }
        List<List<Integer>> itemNext = new ArrayList<>();
        List<List<Integer>> groupNext = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemNext.add(new ArrayList<>());
        }
        for (int i = 0; i < groups; i++) {
            groupNext.add(new ArrayList<>());
        }
        int[] itemIn = new int[n];
        int[] groupIn = new int[groups];
        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemNext.get(b).add(i);
                itemIn[i]++;
                if (g[b] != g[i]) { // a dependency between different groups orders the groups
                    groupNext.get(g[b]).add(g[i]);
                    groupIn[g[i]]++;
                }
            }
        }
        List<Integer> itemOrder = topologicalOrder(itemNext, itemIn);
        List<Integer> groupOrder = topologicalOrder(groupNext, groupIn);
        if (itemOrder == null || groupOrder == null) {
            return new int[0];
        }
        List<List<Integer>> members = new ArrayList<>();
        for (int i = 0; i < groups; i++) {
            members.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            members.get(g[item]).add(item); // inside a group the items keep their topological order
        }
        int[] res = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : members.get(grp)) {
                res[idx++] = item;
            }
        }
        return res;
    }

    /** Kahn's algorithm; null if the graph has a cycle. */
    private List<Integer> topologicalOrder(List<List<Integer>> next, int[] indegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : next.get(u)) {
                if (--indegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
        return order.size() == indegree.length ? order : null;
    }
}
