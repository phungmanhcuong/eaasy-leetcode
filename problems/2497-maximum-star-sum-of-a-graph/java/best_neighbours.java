class Solution {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;
        List<List<Integer>> gain = new ArrayList<>(); // positive neighbour values of each node
        for (int i = 0; i < n; i++) {
            gain.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            if (vals[e[1]] > 0) {
                gain.get(e[0]).add(vals[e[1]]);
            }
            if (vals[e[0]] > 0) {
                gain.get(e[1]).add(vals[e[0]]);
            }
        }
        int best = Integer.MIN_VALUE;
        for (int v = 0; v < n; v++) {
            List<Integer> g = gain.get(v);
            g.sort(Collections.reverseOrder());
            int sum = vals[v];
            for (int i = 0; i < Math.min(k, g.size()); i++) {
                sum += g.get(i); // only neighbours that add something
            }
            best = Math.max(best, sum);
        }
        return best;
    }
}
