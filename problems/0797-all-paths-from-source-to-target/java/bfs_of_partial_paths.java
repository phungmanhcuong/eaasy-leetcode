class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int target = graph.length - 1;
        List<List<Integer>> res = new ArrayList<>();
        Deque<List<Integer>> queue = new ArrayDeque<>();
        queue.add(new ArrayList<>(List.of(0)));
        while (!queue.isEmpty()) {
            List<Integer> path = queue.poll();
            int last = path.get(path.size() - 1);
            if (last == target) {
                res.add(path);
                continue;
            }
            for (int next : graph[last]) {
                List<Integer> longer = new ArrayList<>(path); // every partial path is its own list
                longer.add(next);
                queue.add(longer);
            }
        }
        return res;
    }
}
