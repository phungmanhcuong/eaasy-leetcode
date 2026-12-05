class Solution {
    public int numSquares(int n) {
        boolean[] seen = new boolean[n + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(n);
        seen[n] = true;
        int steps = 0;
        while (!queue.isEmpty()) {
            steps++;
            for (int k = queue.size(); k > 0; k--) {
                int rest = queue.poll();
                for (int s = 1; s * s <= rest; s++) {
                    int next = rest - s * s;
                    if (next == 0) {
                        return steps; // the first level that reaches 0 uses the fewest squares
                    }
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.add(next);
                    }
                }
            }
        }
        return steps;
    }
}
