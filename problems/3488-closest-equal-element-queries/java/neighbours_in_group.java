class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < n; i++) {
            where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
        }
        int[] best = new int[n];
        for (List<Integer> pos : where.values()) {
            int m = pos.size();
            for (int t = 0; t < m; t++) {
                if (m == 1) {
                    best[pos.get(t)] = -1; // no other equal value
                    continue;
                }
                int i = pos.get(t);
                int prev = pos.get((t - 1 + m) % m); // neighbours in the group, wrapping around
                int next = pos.get((t + 1) % m);
                best[i] = Math.min(circle(i, prev, n), circle(i, next, n));
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int q : queries) {
            res.add(best[q]);
        }
        return res;
    }

    private int circle(int a, int b, int n) {
        int d = Math.abs(a - b);
        return Math.min(d, n - d); // either way round
    }
}
