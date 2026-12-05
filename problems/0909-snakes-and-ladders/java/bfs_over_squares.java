class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int last = n * n;
        int[] jump = new int[last + 1]; // jump[s]: destination of the snake or ladder on square s, or -1
        int square = 1;
        for (int r = n - 1, row = 0; r >= 0; r--, row++) { // rows from the bottom, alternating direction
            for (int k = 0; k < n; k++) {
                int c = row % 2 == 0 ? k : n - 1 - k;
                jump[square++] = board[r][c];
            }
        }
        int[] dist = new int[last + 1];
        Arrays.fill(dist, -1);
        dist[1] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(1);
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            if (cur == last) {
                return dist[cur];
            }
            for (int next = cur + 1; next <= Math.min(cur + 6, last); next++) {
                int dest = jump[next] != -1 ? jump[next] : next; // at most one snake or ladder per move
                if (dist[dest] < 0) {
                    dist[dest] = dist[cur] + 1;
                    queue.add(dest);
                }
            }
        }
        return -1;
    }
}
