class Solution {
    public int minOperations(int[] nums, int k) {
        int n = nums.length;
        if (k == 0) {
            return 0;
        }
        if (k > n / 2) {
            return -1; // peaks cannot be neighbours
        }
        long[] val = new long[n]; // cost to make i a peak
        for (int i = 0; i < n; i++) {
            int a = nums[(i - 1 + n) % n];
            int b = nums[(i + 1) % n];
            val[i] = Math.max(0, (long) Math.max(a, b) + 1 - nums[i]);
        }
        int[] left = new int[n];
        int[] right = new int[n];
        boolean[] gone = new boolean[n];
        for (int i = 0; i < n; i++) {
            left[i] = (i - 1 + n) % n;
            right[i] = (i + 1) % n;
        }
        PriorityQueue<long[]> heap = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        for (int i = 0; i < n; i++) {
            heap.add(new long[] {val[i], i});
        }
        long total = 0;
        for (int t = 0; t < k; t++) {
            long[] top = heap.poll();
            int x = (int) top[1];
            if (gone[x] || top[0] != val[x]) {
                t--; // stale entry
                continue;
            }
            total += val[x];
            int l = left[x];
            int r = right[x];
            val[x] = val[l] + val[r] - val[x]; // taking this later = swap x for both neighbours
            gone[l] = true;
            gone[r] = true;
            left[x] = left[l];
            right[x] = right[r];
            right[left[x]] = x;
            left[right[x]] = x;
            heap.add(new long[] {val[x], x});
        }
        return (int) total;
    }
}
