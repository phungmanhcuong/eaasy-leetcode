class Solution {
    public int minCost(int[] houses, int[][] cost, int m, int n, int target) {
        final int none = Integer.MAX_VALUE / 2;
        int[][] best = new int[n + 1][target + 1]; // best[c][g]: cheapest so far, last house colour c, g groups
        for (int[] row : best) {
            Arrays.fill(row, none);
        }
        for (int c = 1; c <= n; c++) { // the first house always starts group 1
            if (houses[0] == 0) {
                best[c][1] = cost[0][c - 1];
            } else if (houses[0] == c) {
                best[c][1] = 0;
            }
        }
        for (int i = 1; i < m; i++) {
            int[][] next = new int[n + 1][target + 1];
            for (int[] row : next) {
                Arrays.fill(row, none);
            }
            for (int c = 1; c <= n; c++) {
                if (houses[i] != 0 && houses[i] != c) {
                    continue; // already painted another colour
                }
                int paint = houses[i] == 0 ? cost[i][c - 1] : 0;
                for (int g = 1; g <= target; g++) {
                    int value = best[c][g]; // same colour as the house before: same group
                    for (int pc = 1; pc <= n; pc++) {
                        if (pc != c) {
                            value = Math.min(value, best[pc][g - 1]); // a different colour starts a new group
                        }
                    }
                    if (value < none) {
                        next[c][g] = value + paint;
                    }
                }
            }
            best = next;
        }
        int answer = none;
        for (int c = 1; c <= n; c++) {
            answer = Math.min(answer, best[c][target]);
        }
        return answer >= none ? -1 : answer;
    }
}
