class Solution {
    private int[][] mx;
    private int[][] mn;

    public long maxTotalValue(int[] nums, int k) {
        int n = nums.length;
        int levels = 1;
        while ((1 << levels) <= n) {
            levels++;
        }
        mx = new int[levels][];
        mn = new int[levels][];
        mx[0] = nums.clone();
        mn[0] = nums.clone();
        for (int j = 1; j < levels; j++) {
            int len = n - (1 << j) + 1;
            mx[j] = new int[len];
            mn[j] = new int[len];
            for (int i = 0; i < len; i++) {
                mx[j][i] = Math.max(mx[j - 1][i], mx[j - 1][i + (1 << (j - 1))]);
                mn[j][i] = Math.min(mn[j - 1][i], mn[j - 1][i + (1 << (j - 1))]);
            }
        }
        PriorityQueue<long[]> heap = new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0])); // {value, l, r}
        Set<Long> seen = new HashSet<>();
        heap.add(new long[] {value(0, n - 1), 0, n - 1});
        seen.add((long) n - 1);
        long total = 0;
        for (int t = 0; t < k && !heap.isEmpty(); t++) {
            long[] top = heap.poll();
            total += top[0];
            int l = (int) top[1];
            int r = (int) top[2];
            if (l < r) { // its two shorter neighbours can only be worth less or the same
                push(heap, seen, l + 1, r, n);
                push(heap, seen, l, r - 1, n);
            }
        }
        return total;
    }

    private void push(PriorityQueue<long[]> heap, Set<Long> seen, int l, int r, int n) {
        if (seen.add((long) l * n + r)) {
            heap.add(new long[] {value(l, r), l, r});
        }
    }

    private long value(int l, int r) {
        int j = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        int hi = Math.max(mx[j][l], mx[j][r - (1 << j) + 1]);
        int lo = Math.min(mn[j][l], mn[j][r - (1 << j) + 1]);
        return (long) hi - lo;
    }
}
