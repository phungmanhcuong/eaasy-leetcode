class Solution {
    private Map<Integer, Integer> indexOf;
    private int[] stones;
    private Boolean[][] memo;

    public boolean canCross(int[] stones) {
        this.stones = stones;
        int n = stones.length;
        indexOf = new HashMap<>();
        for (int i = 0; i < n; i++) {
            indexOf.put(stones[i], i);
        }
        memo = new Boolean[n][n + 1]; // the jump made from stone i is at most i + 1
        return reach(0, 0);
    }

    /** Can the last stone be reached from stone i, having arrived there with a jump of k? */
    private boolean reach(int i, int k) {
        if (i == stones.length - 1) {
            return true;
        }
        if (memo[i][k] != null) {
            return memo[i][k];
        }
        boolean res = false;
        for (int next = k - 1; next <= k + 1 && !res; next++) {
            if (next > 0) {
                Integer j = indexOf.get(stones[i] + next);
                if (j != null) {
                    res = reach(j, next);
                }
            }
        }
        memo[i][k] = res;
        return res;
    }
}
