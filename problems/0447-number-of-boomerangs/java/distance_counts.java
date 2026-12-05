class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int total = 0;
        Map<Integer, Integer> atDistance = new HashMap<>();
        for (int[] mid : points) { // mid is the point i of the tuple (i, j, k)
            atDistance.clear();
            for (int[] p : points) {
                int dx = p[0] - mid[0];
                int dy = p[1] - mid[1];
                atDistance.merge(dx * dx + dy * dy, 1, Integer::sum); // squared distance: no square roots
            }
            for (int k : atDistance.values()) {
                total += k * (k - 1); // ordered pairs (j, k) among the k points at this distance
            }
        }
        return total;
    }
}
