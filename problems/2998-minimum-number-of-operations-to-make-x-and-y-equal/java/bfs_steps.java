class Solution {
    public int minimumOperationsToMakeEqual(int x, int y) {
        if (x <= y) {
            return y - x; // dividing only makes it smaller
        }
        int limit = x + 11; // going higher than this never helps
        int[] dist = new int[limit + 1];
        Arrays.fill(dist, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        dist[x] = 0;
        queue.add(x);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            if (v == y) {
                return dist[v];
            }
            int[] next = {v % 11 == 0 ? v / 11 : -1, v % 5 == 0 ? v / 5 : -1, v - 1, v + 1};
            for (int u : next) {
                if (u >= 0 && u <= limit && dist[u] == -1) {
                    dist[u] = dist[v] + 1;
                    queue.add(u);
                }
            }
        }
        return -1; // never reached
    }
}
