class Solution {
    public int minimumJumps(int[] forbidden, int a, int b, int x) {
        int limit = x + a + b;
        for (int f : forbidden) {
            limit = Math.max(limit, f + a + b);
        }
        boolean[] blocked = new boolean[limit + 1];
        for (int f : forbidden) {
            blocked[f] = true;
        }
        boolean[][] seen = new boolean[limit + 1][2]; // [position][1 if we arrived by jumping back]
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {0, 0});
        seen[0][0] = true;
        int steps = 0;
        while (!queue.isEmpty()) {
            for (int size = queue.size(); size > 0; size--) {
                int[] cur = queue.poll();
                int pos = cur[0];
                if (pos == x) {
                    return steps;
                }
                int fwd = pos + a;
                if (fwd <= limit && !blocked[fwd] && !seen[fwd][0]) {
                    seen[fwd][0] = true;
                    queue.add(new int[] {fwd, 0});
                }
                int back = pos - b;
                if (cur[1] == 0 && back >= 0 && !blocked[back] && !seen[back][1]) { // no two backs in a row
                    seen[back][1] = true;
                    queue.add(new int[] {back, 1});
                }
            }
            steps++;
        }
        return -1;
    }
}
