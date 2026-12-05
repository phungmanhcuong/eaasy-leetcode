class Solution {
    public int componentValue(int[] nums, int[][] edges) {
        int n = nums.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] order = new int[n]; // parents before children
        int[] parent = new int[n];
        Arrays.fill(parent, -2);
        parent[0] = -1;
        int k = 0;
        order[k++] = 0;
        for (int i = 0; i < k; i++) {
            for (int u : adj.get(order[i])) {
                if (parent[u] == -2) {
                    parent[u] = order[i];
                    order[k++] = u;
                }
            }
        }
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        for (int parts = n; parts > 1; parts--) { // more parts means more deleted edges
            if (total % parts != 0) {
                continue;
            }
            int target = total / parts;
            int[] sum = nums.clone();
            boolean ok = true;
            for (int i = n - 1; i > 0 && ok; i--) { // children before parents
                int v = order[i];
                if (sum[v] > target) {
                    ok = false; // this piece is already too heavy
                } else if (sum[v] < target) {
                    sum[parent[v]] += sum[v]; // not done yet: it joins its parent's piece
                } // sum == target: cut the edge above v
            }
            if (ok && sum[0] == target) {
                return parts - 1;
            }
        }
        return 0;
    }
}
