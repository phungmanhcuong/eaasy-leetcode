class Solution {
    private int[] parent;

    public int minCost(int n, int[][] edges, int k) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int[][] sorted = edges.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2])); // cheapest first
        int groups = n;
        int answer = 0;
        for (int[] e : sorted) {
            if (groups <= k) {
                break; // few enough groups already
            }
            int a = find(e[0]);
            int b = find(e[1]);
            if (a != b) {
                parent[a] = b;
                groups--;
                answer = e[2]; // the heaviest edge needed so far
            }
        }
        return answer;
    }

    private int find(int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
