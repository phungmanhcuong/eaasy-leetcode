class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        TreeMap<Integer, Integer> counts = new TreeMap<>();
        for (int c : candidates) {
            counts.merge(c, 1, Integer::sum);
        }
        int[] values = new int[counts.size()];
        int[] limits = new int[counts.size()];
        int k = 0;
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            values[k] = e.getKey();
            limits[k++] = e.getValue();
        }
        List<List<Integer>> res = new ArrayList<>();
        build(values, limits, 0, target, new ArrayList<>(), res);
        return res;
    }

    /** Decide for the distinct value at index idx how many copies to take: 0 .. its count. */
    private void build(int[] values, int[] limits, int idx, int remaining, List<Integer> cur, List<List<Integer>> res) {
        if (remaining == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (idx == values.length || values[idx] > remaining) {
            return;
        }
        build(values, limits, idx + 1, remaining, cur, res); // take none of this value
        int taken = 0;
        while (taken < limits[idx] && remaining >= values[idx]) {
            cur.add(values[idx]);
            remaining -= values[idx];
            taken++;
            build(values, limits, idx + 1, remaining, cur, res); // take `taken` copies
        }
        for (int t = 0; t < taken; t++) {
            cur.remove(cur.size() - 1);
        }
    }
}
