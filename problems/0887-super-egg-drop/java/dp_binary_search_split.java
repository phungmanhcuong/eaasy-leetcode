class Solution {
    private int[][] memo;

    public int superEggDrop(int k, int n) {
        memo = new int[k + 1][n + 1];
        return drops(k, n);
    }

    /** Fewest moves that are certain to suffice with `eggs` eggs and `floors` floors. */
    private int drops(int eggs, int floors) {
        if (floors == 0) {
            return 0;
        }
        if (eggs == 1) {
            return floors; // no risk can be taken: try every floor from the bottom
        }
        if (memo[eggs][floors] != 0) {
            return memo[eggs][floors];
        }
        // dropping from floor x: breaks -> drops(eggs - 1, x - 1), grows with x;
        //                        survives -> drops(eggs, floors - x), shrinks with x: find where they cross
        int lo = 1;
        int hi = floors;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (drops(eggs - 1, mid - 1) < drops(eggs, floors - mid)) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        int best = 1 + Math.max(drops(eggs - 1, lo - 1), drops(eggs, floors - lo));
        if (lo > 1) { // the crossing may be better just to the left
            best = Math.min(best, 1 + Math.max(drops(eggs - 1, lo - 2), drops(eggs, floors - lo + 1)));
        }
        memo[eggs][floors] = best;
        return best;
    }
}
