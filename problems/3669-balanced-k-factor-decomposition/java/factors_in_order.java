class Solution {
    private int[] best;
    private int bestDiff;

    public int[] minDifference(int n, int k) {
        bestDiff = Integer.MAX_VALUE;
        search(n, k, 1, new int[k], 0);
        return best;
    }

    /** Choose factors in non-decreasing order; left is what still has to be split. */
    private void search(int left, int k, int low, int[] cur, int pos) {
        if (pos == k - 1) {
            if (left >= low) { // the last factor takes the rest
                cur[pos] = left;
                int diff = left - cur[0];
                if (diff < bestDiff) {
                    bestDiff = diff;
                    best = cur.clone();
                }
            }
            return;
        }
        for (int f = low; (long) f * f <= left || f == low; f++) {
            if (left % f == 0 && f <= left) {
                cur[pos] = f;
                search(left / f, k, f, cur, pos + 1);
            }
            if ((long) f * f > left) {
                break;
            }
        }
    }
}
