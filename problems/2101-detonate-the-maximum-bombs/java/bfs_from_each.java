class Solution {
    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;
        List<List<Integer>> reach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reach.add(new ArrayList<>());
            for (int j = 0; j < n; j++) {
                long dx = bombs[i][0] - bombs[j][0];
                long dy = bombs[i][1] - bombs[j][1];
                long r = bombs[i][2];
                if (i != j && dx * dx + dy * dy <= r * r) { // 64-bit: the squares are large
                    reach.get(i).add(j);
                }
            }
        }
        int best = 0;
        for (int s = 0; s < n; s++) {
            boolean[] seen = new boolean[n];
            seen[s] = true;
            Deque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            int count = 1;
            while (!queue.isEmpty()) {
                for (int j : reach.get(queue.poll())) {
                    if (!seen[j]) {
                        seen[j] = true;
                        count++;
                        queue.add(j);
                    }
                }
            }
            best = Math.max(best, count);
        }
        return best;
    }
}
