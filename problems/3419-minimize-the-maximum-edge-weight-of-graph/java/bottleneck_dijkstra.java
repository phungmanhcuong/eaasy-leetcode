class Solution {
    public int minMaxWeight(int n, int[][] edges, int threshold) {
        List<List<int[]>> into = new ArrayList<>(); // reversed edges: who can reach this node
        for (int i = 0; i < n; i++) {
            into.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            into.get(e[1]).add(new int[] {e[0], e[2]});
        }
        int[] cost = new int[n]; // smallest possible heaviest edge on a path to node 0
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[0] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        heap.add(new int[] {0, 0});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int v = cur[1];
            if (cur[0] > cost[v]) {
                continue;
            }
            for (int[] e : into.get(v)) {
                int c = Math.max(cur[0], e[1]); // a path costs its heaviest edge
                if (c < cost[e[0]]) {
                    cost[e[0]] = c;
                    heap.add(new int[] {c, e[0]});
                }
            }
        }
        int answer = 0;
        for (int c : cost) {
            if (c == Integer.MAX_VALUE) {
                return -1; // some node cannot reach 0
            }
            answer = Math.max(answer, c);
        }
        return answer;
    }
}
