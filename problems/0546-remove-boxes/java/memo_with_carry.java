class Solution {
    private int[] boxes;
    private int[][][] memo;

    public int removeBoxes(int[] boxes) {
        this.boxes = boxes;
        int n = boxes.length;
        memo = new int[n][n][n];
        return best(0, n - 1, 0);
    }

    /**
     * Best score for boxes[l..r] when k further boxes of the colour boxes[l] are already attached to the left of l
     * (they will be removed together with boxes[l]).
     */
    private int best(int l, int r, int k) {
        if (l > r) {
            return 0;
        }
        while (l < r && boxes[l + 1] == boxes[l]) { // absorb a run of equal boxes into the carried group
            l++;
            k++;
        }
        if (memo[l][r][k] != 0) {
            return memo[l][r][k];
        }
        // option 1: remove the group of k + 1 boxes now
        int res = (k + 1) * (k + 1) + best(l + 1, r, 0);
        // option 2: keep the group, first clear everything up to a later box of the same colour, then merge
        for (int m = l + 1; m <= r; m++) {
            if (boxes[m] == boxes[l]) {
                res = Math.max(res, best(l + 1, m - 1, 0) + best(m, r, k + 1));
            }
        }
        memo[l][r][k] = res;
        return res;
    }
}
