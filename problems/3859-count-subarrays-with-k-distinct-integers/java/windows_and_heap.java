class Solution {
    public long countSubarrays(int[] nums, int k, int m) {
        int n = nums.length;
        int maxV = 0;
        for (int x : nums) {
            maxV = Math.max(maxV, x);
        }
        int[] cntA = new int[maxV + 1]; // window [a, r]: at most k distinct
        int[] cntB = new int[maxV + 1]; // window [b, r]: at most k - 1 distinct
        int distA = 0;
        int distB = 0;
        int a = 0;
        int b = 0;
        List<List<Integer>> occ = new ArrayList<>(); // positions of each value so far
        for (int v = 0; v <= maxV; v++) {
            occ.add(new ArrayList<>());
        }
        int[] last = new int[maxV + 1];
        PriorityQueue<long[]> heap = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0])); // {q, value, time}
        long total = 0;
        for (int r = 0; r < n; r++) {
            int v = nums[r];
            if (cntA[v]++ == 0) {
                distA++;
            }
            if (cntB[v]++ == 0) {
                distB++;
            }
            while (distA > k) {
                if (--cntA[nums[a++]] == 0) {
                    distA--;
                }
            }
            while (distB > k - 1) {
                if (--cntB[nums[b++]] == 0) {
                    distB--;
                }
            }
            occ.get(v).add(r);
            last[v] = r;
            List<Integer> o = occ.get(v);
            long q = o.size() >= m ? o.get(o.size() - m) : -1; // left end must be at or before this
            heap.add(new long[] {q, v, r});
            int hi = b - 1; // left ends a .. b - 1 have exactly k distinct values
            if (a > hi) {
                continue;
            }
            while (true) { // drop entries that are out of date or for values no longer in [hi, r]
                long[] top = heap.peek();
                if (top[2] == last[(int) top[1]] && last[(int) top[1]] >= hi) {
                    break;
                }
                heap.poll();
            }
            long bound = Math.min(hi, heap.peek()[0]);
            if (bound >= a) {
                total += bound - a + 1;
            }
        }
        return total;
    }
}
