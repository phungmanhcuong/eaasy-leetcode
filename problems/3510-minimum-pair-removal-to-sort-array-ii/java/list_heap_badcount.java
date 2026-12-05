class Solution {
    private long[] val;
    private int[] nxt;
    private int[] prv;
    private int bad; // neighbour pairs that are out of order

    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        val = new long[n];
        nxt = new int[n];
        prv = new int[n];
        PriorityQueue<long[]> heap = new PriorityQueue<>( // {sum, left index, right index}
                (a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        for (int i = 0; i < n; i++) {
            val[i] = nums[i];
            nxt[i] = i + 1 < n ? i + 1 : -1;
            prv[i] = i - 1;
        }
        boolean[] alive = new boolean[n];
        Arrays.fill(alive, true);
        for (int i = 0; i + 1 < n; i++) {
            mark(i, 1);
            heap.add(new long[] {val[i] + val[i + 1], i, i + 1});
        }
        int ops = 0;
        while (bad > 0) {
            long[] top = heap.poll();
            int i = (int) top[1];
            int j = (int) top[2];
            if (!alive[i] || !alive[j] || nxt[i] != j || val[i] + val[j] != top[0]) {
                continue; // an old entry
            }
            int p = prv[i];
            int q = nxt[j];
            if (p != -1) {
                mark(p, -1); // these pairs change, so take them out first
            }
            mark(i, -1);
            mark(j, -1);
            val[i] += val[j]; // j merges into i
            alive[j] = false;
            nxt[i] = q;
            if (q != -1) {
                prv[q] = i;
            }
            if (p != -1) {
                mark(p, 1);
                heap.add(new long[] {val[p] + val[i], p, i});
            }
            if (q != -1) {
                mark(i, 1);
                heap.add(new long[] {val[i] + val[q], i, q});
            }
            ops++;
        }
        return ops;
    }

    /** Add (d = 1) or remove (d = -1) the pair (i, next of i) from the out-of-order count. */
    private void mark(int i, int d) {
        if (nxt[i] != -1 && val[i] > val[nxt[i]]) {
            bad += d;
        }
    }
}
