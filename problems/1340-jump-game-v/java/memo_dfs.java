class Solution {
    private int[] arr;
    private int d;
    private int[] memo;

    public int maxJumps(int[] arr, int d) {
        this.arr = arr;
        this.d = d;
        memo = new int[arr.length];
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            best = Math.max(best, visit(i));
        }
        return best;
    }

    /** Most indices visited starting from i. */
    private int visit(int i) {
        if (memo[i] != 0) {
            return memo[i];
        }
        int best = 1;
        for (int dir = -1; dir <= 1; dir += 2) {
            for (int step = 1; step <= d; step++) {
                int j = i + dir * step;
                if (j < 0 || j >= arr.length || arr[j] >= arr[i]) {
                    break; // a bar at least as tall blocks this direction
                }
                best = Math.max(best, 1 + visit(j));
            }
        }
        memo[i] = best;
        return best;
    }
}
