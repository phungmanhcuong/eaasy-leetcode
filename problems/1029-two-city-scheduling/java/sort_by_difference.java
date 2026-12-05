class Solution {
    public int twoCitySchedCost(int[][] costs) {
        int[][] sorted = costs.clone();
        // how much is saved (or lost) by choosing A over B, most favourable to A first
        Arrays.sort(sorted, (p, q) -> Integer.compare(p[0] - p[1], q[0] - q[1]));
        int n = sorted.length / 2;
        int total = 0;
        for (int i = 0; i < 2 * n; i++) {
            total += i < n ? sorted[i][0] : sorted[i][1]; // the first half flies to A, the rest to B
        }
        return total;
    }
}
