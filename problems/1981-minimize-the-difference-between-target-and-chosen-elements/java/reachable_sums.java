class Solution {
    public int minimizeTheDifference(int[][] mat, int target) {
        final int cap = 4900; // 70 rows * 70: no sum is bigger
        boolean[] can = new boolean[cap + 1];
        can[0] = true;
        for (int[] row : mat) {
            boolean[] next = new boolean[cap + 1];
            int smallestOver = Integer.MAX_VALUE; // the smallest sum above the target in this row step
            for (int s = 0; s <= cap; s++) {
                if (!can[s]) {
                    continue;
                }
                for (int x : row) {
                    int t = s + x;
                    if (t > target) {
                        smallestOver = Math.min(smallestOver, t); // only the smallest one above can matter
                    } else {
                        next[t] = true;
                    }
                }
            }
            if (smallestOver <= cap) {
                next[smallestOver] = true;
            }
            can = next;
        }
        int best = Integer.MAX_VALUE;
        for (int s = 0; s <= cap; s++) {
            if (can[s]) {
                best = Math.min(best, Math.abs(s - target));
            }
        }
        return best;
    }
}
