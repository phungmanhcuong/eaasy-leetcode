class Solution {
    private int size;
    private int[] tree; // range maximum over values

    public int lengthOfLIS(int[] nums, int k) {
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, x);
        }
        size = 1;
        while (size <= top) {
            size *= 2;
        }
        tree = new int[2 * size];
        int best = 0;
        for (int x : nums) {
            int len = 1 + query(Math.max(1, x - k), x - 1); // extend the best chain ending just below x
            update(x, len);
            best = Math.max(best, len);
        }
        return best;
    }

    private void update(int pos, int value) {
        int i = pos + size;
        tree[i] = Math.max(tree[i], value);
        for (i /= 2; i > 0; i /= 2) {
            tree[i] = Math.max(tree[2 * i], tree[2 * i + 1]);
        }
    }

    private int query(int lo, int hi) { // max over values lo..hi
        int res = 0;
        for (int l = lo + size, r = hi + size + 1; l < r; l /= 2, r /= 2) {
            if ((l & 1) == 1) {
                res = Math.max(res, tree[l++]);
            }
            if ((r & 1) == 1) {
                res = Math.max(res, tree[--r]);
            }
        }
        return res;
    }
}
