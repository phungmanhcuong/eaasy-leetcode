class Solution {
    private char[] s;
    private int[] pre; // longest run starting at the node's left end
    private int[] suf; // longest run ending at the node's right end
    private int[] best; // longest run inside the node

    public int[] longestRepeating(String str, String queryCharacters, int[] queryIndices) {
        s = str.toCharArray();
        int n = s.length;
        pre = new int[4 * n];
        suf = new int[4 * n];
        best = new int[4 * n];
        build(1, 0, n - 1);
        int[] res = new int[queryIndices.length];
        for (int q = 0; q < res.length; q++) {
            s[queryIndices[q]] = queryCharacters.charAt(q);
            update(1, 0, n - 1, queryIndices[q]);
            res[q] = best[1];
        }
        return res;
    }

    private void build(int node, int lo, int hi) {
        if (lo == hi) {
            pre[node] = suf[node] = best[node] = 1;
            return;
        }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid);
        build(2 * node + 1, mid + 1, hi);
        merge(node, lo, mid, hi);
    }

    private void update(int node, int lo, int hi, int pos) {
        if (lo == hi) {
            return; // a single letter is always a run of 1
        }
        int mid = (lo + hi) / 2;
        if (pos <= mid) {
            update(2 * node, lo, mid, pos);
        } else {
            update(2 * node + 1, mid + 1, hi, pos);
        }
        merge(node, lo, mid, hi);
    }

    private void merge(int node, int lo, int mid, int hi) {
        int l = 2 * node;
        int r = 2 * node + 1;
        boolean join = s[mid] == s[mid + 1]; // the runs at the middle can join
        pre[node] = pre[l] == mid - lo + 1 && join ? pre[l] + pre[r] : pre[l];
        suf[node] = suf[r] == hi - mid && join ? suf[r] + suf[l] : suf[r];
        best[node] = Math.max(Math.max(best[l], best[r]), join ? suf[l] + pre[r] : 0);
    }
}
