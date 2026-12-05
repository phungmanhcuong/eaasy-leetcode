class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<List<Integer>> reports = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reports.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            if (manager[i] != -1) {
                reports.get(manager[i]).add(i);
            }
        }
        int best = 0;
        Deque<int[]> queue = new ArrayDeque<>(); // {employee, minute the news reaches them}
        queue.add(new int[] {headID, 0});
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            best = Math.max(best, cur[1]);
            for (int r : reports.get(cur[0])) {
                queue.add(new int[] {r, cur[1] + informTime[cur[0]]}); // the manager needs informTime minutes
            }
        }
        return best;
    }
}
