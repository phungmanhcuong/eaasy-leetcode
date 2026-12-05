class Solution {
    private int[] res;
    private boolean[] used;
    private int n;

    public int[] constructDistancedSequence(int n) {
        this.n = n;
        res = new int[2 * n - 1];
        used = new boolean[n + 1];
        fill(0);
        return res;
    }

    private boolean fill(int pos) {
        if (pos == res.length) {
            return true; // every place is filled
        }
        if (res[pos] != 0) {
            return fill(pos + 1); // already taken by the second copy of a number
        }
        for (int v = n; v >= 1; v--) { // the largest number first gives the largest sequence
            if (used[v]) {
                continue;
            }
            int other = v == 1 ? pos : pos + v; // the two copies of v are exactly v apart
            if (other >= res.length || res[other] != 0) {
                continue;
            }
            res[pos] = v;
            res[other] = v;
            used[v] = true;
            if (fill(pos + 1)) {
                return true;
            }
            res[pos] = 0; // undo and try a smaller number
            res[other] = 0;
            used[v] = false;
        }
        return false;
    }
}
